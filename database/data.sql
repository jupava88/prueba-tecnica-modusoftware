USE prueba_api;

INSERT IGNORE INTO employees
    (emp_no, birth_date, first_name, last_name, sex, hire_date)
VALUES
    (1001, '1980-05-10', 'JP', 'Gomez', 'F', '2010-03-15'),
    (1002, '1990-08-21', 'Luisa', 'Perez', 'M', '2018-06-01');

INSERT IGNORE INTO departments (dept_no, dept_name)
VALUES ('d001', 'Tecnologia');

INSERT IGNORE INTO dept_manager (dept_no, emp_no, from_date, to_date)
VALUES ('d001', 1001, '2020-01-01', '9999-01-01');

INSERT IGNORE INTO dept_emp (emp_no, dept_no, from_date, to_date)
VALUES ('1002', 'd001', '2018-06-01', '9999-01-01');

INSERT IGNORE INTO titles (emp_no, title, from_date, to_date)
VALUES (1002, 'DeveloperJP', '2018-06-01', '9999-01-01');

INSERT IGNORE INTO salaries (emp_no, salary, from_date, to_date)
VALUES (1002, 5500000, '2020-01-01', '9999-01-01');
