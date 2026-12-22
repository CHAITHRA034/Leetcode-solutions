# Write your MySQL query statement below
SELECT e.name AS employee
FROM employee AS e
INNER JOIN employee  AS m
ON e.managerId=m.id
WHERE e.salary>m.salary;