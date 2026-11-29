# Write your MySQL query statement below
select Department, Employee, Salary from (
    select e.name Employee, d.name Department, e.salary, RANK() OVER ( Partition by e.departmentID order by e.salary desc) as rank_no
    from employee e left join department d on e.departmentId = d.id
) as t where t.rank_no = 1;