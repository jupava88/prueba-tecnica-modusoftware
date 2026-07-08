CREATE DATABASE IF NOT EXISTS prueba_api
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE prueba_api;

CREATE TABLE IF NOT EXISTS employees (
    emp_no INT NOT NULL,
    birth_date DATE NOT NULL,
    first_name VARCHAR(14) NOT NULL,
    last_name VARCHAR(16) NOT NULL,
    sex ENUM('M', 'F') NOT NULL,
    hire_date DATE NOT NULL,
    CONSTRAINT pk_employees PRIMARY KEY (emp_no)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS departments (
    dept_no CHAR(4) NOT NULL,
    dept_name VARCHAR(40) NOT NULL,
    CONSTRAINT pk_departments PRIMARY KEY (dept_no)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS dept_manager (
    dept_no CHAR(4) NOT NULL,
    emp_no INT NOT NULL,
    from_date DATE NOT NULL,
    to_date DATE NOT NULL,
    CONSTRAINT pk_dept_manager PRIMARY KEY (dept_no, emp_no),
    CONSTRAINT fk_dept_manager_department
        FOREIGN KEY (dept_no) REFERENCES departments (dept_no),
    CONSTRAINT fk_dept_manager_employee
        FOREIGN KEY (emp_no) REFERENCES employees (emp_no)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS dept_emp (
    emp_no INT NOT NULL,
    dept_no CHAR(4) NOT NULL,
    from_date DATE NOT NULL,
    to_date DATE NOT NULL,
    CONSTRAINT pk_dept_emp PRIMARY KEY (emp_no, dept_no),
    CONSTRAINT fk_dept_emp_employee
        FOREIGN KEY (emp_no) REFERENCES employees (emp_no),
    CONSTRAINT fk_dept_emp_department
        FOREIGN KEY (dept_no) REFERENCES departments (dept_no)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS titles (
    emp_no INT NOT NULL,
    title VARCHAR(50) NOT NULL,
    from_date DATE NOT NULL,
    to_date DATE NOT NULL,
    CONSTRAINT pk_titles PRIMARY KEY (emp_no, title),
    CONSTRAINT fk_titles_employee
        FOREIGN KEY (emp_no) REFERENCES employees (emp_no)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS salaries (
    emp_no INT NOT NULL,
    salary INT NOT NULL,
    from_date DATE NOT NULL,
    to_date DATE NOT NULL,
    CONSTRAINT pk_salaries PRIMARY KEY (emp_no, from_date, to_date),
    CONSTRAINT fk_salaries_employee
        FOREIGN KEY (emp_no) REFERENCES employees (emp_no)
) ENGINE = InnoDB;
