CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
  RETURN (
      select salary from (
        select salary, DENSE_RANK() over(order by salary desc) as rnk from employee
      ) as temp where rnk = N limit 1
  );
END