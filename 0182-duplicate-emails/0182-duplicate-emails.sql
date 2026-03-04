# Write your MySQL query statement below
select email
from Person 
Group By Email
Having count(Email)>1