select * from employees;

-- a)
select *
from employees
where SALARY between 7000 and 10000
order by SALARY asc;

select * from departments;

-- b)
select *
from employees
where FIRST_NAME = 'John' and LAST_NAME = 'Russell';

select *
from employees
where MANAGER_ID = 145;

select *
from employees
where MANAGER_ID = (
select ID from employees where FIRST_NAME = 'John' and LAST_NAME = 'Russell'
);

-- c)
select count()
from employees e join jobs j on e.JOB_ID = j.ID
where j.name = 'Sales Manager';

-- d)
select j.NAME, count(), avg(e.SALARY)
from employees e
join jobs j on e.JOB_ID = j.ID
group by j.NAME
order by j.NAME;

-- e)
select j.NAME, count(), avg(e.SALARY)
from employees e
join jobs j on e.JOB_ID = j.ID
group by j.NAME
having count() > 1
order by count() desc;

select JobName, EmployeeCount
from (
select j.NAME JobName, count() EmployeeCount
from employees e
join jobs j on e.JOB_ID = j.ID
group by j.NAME
order by count() desc)
where EmployeeCount > 1;

-- f)
select j.NAME, min(e.SALARY), max(SALARY), MIN_SALARY, MAX_SALARY
from employees e
join jobs j on e.JOB_ID = j.ID
group by j.NAME
order by j.NAME asc;