-- ===========================
-- Ex4. Employees (SOLUTION)
-- ===========================

-- !NOTE: before working on your solution, check/run the separate INIT script!

pragma foreign_keys = on; --make sure FK checks are on

---------------------------------------------------------
-- TODO: YOUR SOLUTION BELOW (after you ran init script)
---------------------------------------------------------

select * from regions;
select * from countries;
select * from locations;
select * from departments;
select * from jobs;
select * from employees;
select * from job_history;

--1.1
select *
from employees
where length(FIRST_NAME) > 7;

--1.2 ar fi trebuit sa mearga si cu functie "like '[ajm]%', dar nu merge si nu inteleg de ce"
select FIRST_NAME, length(FIRST_NAME) as LengthName
from employees
where FIRST_NAME like 'a%' or FIRST_NAME like 'j%' or FIRST_NAME like 'm%'
order by FIRST_NAME;

--1.3
select FIRST_NAME, LAST_NAME, SALARY, (SALARY*15/100) as TAX
from employees;

--1.4
select departments.ID, departments.NAME
from departments
left join employees on departments.ID = employees.DEPARTMENT_ID
where employees.DEPARTMENT_ID is null
order by departments.ID

--1.5
select FIRST_NAME, LAST_NAME, SALARY
from employees
where SALARY > (
    select salary
    from employees
    where LAST_NAME = 'Bell'
)

--1.6
select employees.ID, employees.FIRST_NAME, employees.LAST_NAME, employees.SALARY
from employees
join jobs on employees.JOB_ID = jobs.ID
where employees.salary > (jobs.MIN_SALARY+jobs.MAX_SALARY)/2;

--2.1
select employees.FIRST_NAME, employees.LAST_NAME, jobs.NAME, employees.SALARY
from employees
join job_history on employees.ID = job_history.EMPLOYEE_ID
join jobs on jobs.ID = job_history.JOB_ID
where employees.SALARY > 10000;

--2.2
select jobs.NAME, employees.FIRST_NAME, employees.LAST_NAME, (employees.SALARY-jobs.MIN_SALARY) as DifferenceSalary
from employees
join jobs on jobs.ID = employees.JOB_ID;

--2.3
select jobs.NAME, avg(employees.SALARY) as AverageSalary
from employees
join jobs on jobs.ID = employees.JOB_ID
group by jobs.NAME;

--2.4
select departments.NAME, employees.FIRST_NAME, employees.LAST_NAME, locations.CITY
from departments
join employees on departments.MANAGER_ID = employees.ID
join locations on locations.ID = departments.LOCATION_ID

--2.5
select departments.ID, departments.NAME, employees.FIRST_NAME
from departments
join employees on departments.MANAGER_ID = employees.ID

--2.6
select job_history.EMPLOYEE_ID, jobs.NAME,
julianday(job_history.END_DATE)- julianday(job_history.START_DATE) as "Days between end date and start date"
from job_history
join jobs on jobs.ID = job_history.JOB_ID
where job_history.DEPARTMENT_ID = 110;

--3.1
UPDATE employees
set PHONE_NUMBER = REPLACE (PHONE_NUMBER , '590', '111');

--3.2
update employees
set EMAIL = EMAIL || '@wantsome.ro'
where EMAIL not like '%@wantsome.ro';

--3.3
update employees
set SALARY = 8000
where ID = 105 and SALARY < 5000;

--3.4
update employees
set JOB_ID = 'SH_CLERK'
where ID = 118 and DEPARTMENT_ID = 30 and JOB_ID not like 'SH%';

--3.5
UPDATE employees
set SALARY = CASE
			when DEPARTMENT_ID = 40 then SALARY*2
			when DEPARTMENT_ID = 90 then SALARY*3
			when DEPARTMENT_ID = 110 then SALARY*10
			END
where DEPARTMENT_ID in (40, 90, 110);