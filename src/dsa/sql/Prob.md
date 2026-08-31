SQL Day 1 — 10 Problems

Assume:

Employee(
id,
name,
department_id,
salary,
hire_date,
manager_id
)
1. Filtering

Find all employees whose salary is greater than 50,000.

Answer:

SELECT *
FROM Employee
WHERE salary > 50000;
2. Multiple conditions

Find employees whose salary is between 40,000 and 80,000 and whose department is 10.

Answer:

SELECT *
FROM Employee
WHERE salary BETWEEN 40000 AND 80000
AND department_id = 10;
3. Sorting

Find all employees and display them from highest salary to lowest salary.

Answer:

SELECT *
FROM Employee
ORDER BY salary DESC;
4. Count

Find the total number of employees.

Answer:

SELECT COUNT(*) AS total_employees
FROM Employee;
5. GROUP BY

Find the average salary of each department.

Answer:

SELECT department_id,
AVG(salary) AS avg_salary
FROM Employee
GROUP BY department_id;

Pattern: GROUP BY → calculate something separately for each group.

6. HAVING

Find departments whose average salary is greater than 60,000.

Answer:

SELECT department_id,
AVG(salary) AS avg_salary
FROM Employee
GROUP BY department_id
HAVING AVG(salary) > 60000;

Remember:

WHERE → filters rows
HAVING → filters groups
7. DISTINCT

Find all unique department IDs in the Employee table.

Answer:

SELECT DISTINCT department_id
FROM Employee;
8. Maximum salary

Find the employee(s) who have the highest salary.

Answer:

SELECT *
FROM Employee
WHERE salary = (
SELECT MAX(salary)
FROM Employee
);

Important pattern: aggregate + subquery.

9. Second highest salary

Find the second highest distinct salary.

Answer:

SELECT MAX(salary) AS second_highest_salary
FROM Employee
WHERE salary < (
SELECT MAX(salary)
FROM Employee
);
10. Employees earning above average

Find employees whose salary is greater than the overall average salary.

Answer:

SELECT *
FROM Employee
WHERE salary > (
SELECT AVG(salary)
FROM Employee
);