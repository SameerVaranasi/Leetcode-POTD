# Write your MySQL query statement below
SELECT 
    firstName, 
    lastName,
    city,
    state
FROM Person
LEFT JOIN Address 
    ON person.personID = Address.personID;
