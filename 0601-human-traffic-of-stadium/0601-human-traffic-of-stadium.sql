# Write your MySQL query statement below
SELECT id, visit_date, people
FROM (
SELECT id,
LAG(id,1) OVER(ORDER BY id ASC) AS lagid,
LAG(id,2) OVER(ORDER BY id ASC) AS lag2id,
LEAD(id,1) OVER(ORDER BY id ASC) AS LEADid,
LEAD(id,2) OVER(ORDER BY id ASC) AS LEAD2id,
visit_date, people
FROM stadium
WHERE people >= 100
) A
WHERE ((id = lag2id + 2) AND (id = lagid + 1))
OR ((id = lagid + 1) AND (id = Leadid - 1))
OR ((id = leadid-1) AND (id = Lead2id - 2))

ORDER BY Visit_date;