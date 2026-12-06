# Write your MySQL query statement below
SELECT EMAIL AS EmaiL FROM Person GROUP BY email HAVING COUNT(*) > 1;