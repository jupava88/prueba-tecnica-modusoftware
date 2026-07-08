package com.pruebaTecnica.modusoftware.repository;

import com.pruebaTecnica.modusoftware.dto.EmployeeByDepartmentResponse;
import com.pruebaTecnica.modusoftware.dto.EmployeeByManagerResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

@Repository
public class EmployeeRepository {

    private static final String EMPLOYEES_BY_DEPARTMENT = """
            SELECT e.emp_no, e.first_name, e.last_name, e.hire_date,
                   t.title, s.salary, d.dept_name
            FROM employees e
            JOIN dept_emp de ON de.emp_no = e.emp_no
              AND de.to_date = (
                SELECT MAX(de2.to_date) FROM dept_emp de2 WHERE de2.emp_no = e.emp_no
              )
            JOIN departments d ON d.dept_no = de.dept_no
            JOIN titles t ON t.emp_no = e.emp_no
              AND t.to_date = (
                SELECT MAX(t2.to_date) FROM titles t2 WHERE t2.emp_no = e.emp_no
              )
            JOIN salaries s ON s.emp_no = e.emp_no
              AND s.to_date = (
                SELECT MAX(s2.to_date) FROM salaries s2 WHERE s2.emp_no = e.emp_no
              )
            WHERE d.dept_no = ?
            ORDER BY e.emp_no
            """;

    private static final String EMPLOYEES_BY_TITLE_AND_MANAGER = """
            SELECT e.first_name, e.last_name, t.title, s.salary,
                   manager.first_name AS manager_first_name,
                   manager.last_name AS manager_last_name
            FROM employees e
            JOIN titles t ON t.emp_no = e.emp_no
              AND t.to_date = (
                SELECT MAX(t2.to_date) FROM titles t2 WHERE t2.emp_no = e.emp_no
              )
            JOIN salaries s ON s.emp_no = e.emp_no
              AND s.to_date = (
                SELECT MAX(s2.to_date) FROM salaries s2 WHERE s2.emp_no = e.emp_no
              )
            JOIN dept_emp de ON de.emp_no = e.emp_no
              AND de.to_date = (
                SELECT MAX(de2.to_date) FROM dept_emp de2 WHERE de2.emp_no = e.emp_no
              )
            JOIN dept_manager dm ON dm.dept_no = de.dept_no AND dm.emp_no = ?
              AND dm.to_date = (
                SELECT MAX(dm2.to_date)
                FROM dept_manager dm2
                WHERE dm2.dept_no = dm.dept_no AND dm2.emp_no = dm.emp_no
              )
            JOIN employees manager ON manager.emp_no = dm.emp_no
            WHERE LOWER(t.title) = LOWER(?)
            ORDER BY e.last_name, e.first_name
            """;

    private final JdbcTemplate jdbcTemplate;

    public EmployeeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    public boolean departmentExists(String departmentId) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM departments WHERE dept_no = ?"   ,
                Integer.class,
                departmentId
        );
        return count != null && count > 0;
    }

    public boolean titleExists(String title) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM titles WHERE LOWER(title) = LOWER(?)"   ,
                Integer.class,
                title
        );
        return count != null && count > 0;
    }

    public boolean managerExists(int managerId) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM dept_manager WHERE emp_no = ?",
                Integer.class,
                managerId
        );
        return count != null && count > 0;
    }
//  TODO modifico deps
    public boolean employeeExists(int employeeId) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM employees WHERE emp_no = ?" ,
                Integer.class,
                employeeId
        );
        return count != null && count >   0 ;
    }

    public List<EmployeeByDepartmentResponse> findByDepartment(String departmentId) {
        return jdbcTemplate.query(EMPLOYEES_BY_DEPARTMENT, (resultSet, rowNumber) ->
                new EmployeeByDepartmentResponse(
                        resultSet.getInt("emp_no"),


                        resultSet.getString("first_name") + " " + resultSet.getString("last_name"),
                        resultSet.getDate("hire_date").toLocalDate(),
                        resultSet.getString("title"),

                        resultSet.getInt("salary"),
                        resultSet.getString("dept_name")
                ), departmentId);
    }

    public List<EmployeeByManagerResponse> findByTitleAndManager(String title, int managerId) {
        return jdbcTemplate.query(EMPLOYEES_BY_TITLE_AND_MANAGER, (resultSet, rowNumber) -> {
            String firstName = resultSet.getString("first_name");
            String lastName = resultSet.getString("last_name");
            return new EmployeeByManagerResponse(
                    firstName,
                           lastName,
                         buildEmail(firstName, lastName),
                    resultSet.getString("title"),
                                      resultSet.getInt("salary"),
                    BigDecimal.ZERO,
                    resultSet.getString("manager_first_name") + " "
                            + resultSet.getString("manager_last_name")
            );
        }, managerId, title);
    }

    private String buildEmail(String firstName, String lastName) {


           return (firstName + "." + lastName)

                .replace(" ", "")
                .toLowerCase(Locale.ROOT) + "@company.local";
    }
}
