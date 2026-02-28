-- ========================
-- Ex1. Traders (warm-up)
-- ========================

pragma foreign_keys = on; --make sure FK checks are on

----------------------------------------------
-- Init script - tables + sample data
-----------------------------------------------

-- Drop existing tables? (run this manually if needed: select whole text of the row, without the '--' prefix, then: Alt+X)
--drop table transactions;
--drop table traders;

----------------------------------------------
-- TODO: YOUR SOLUTION BELOW
----------------------------------------------

-- Create the 2 tables:
drop table traders;
drop table transactions;

create table traders(
id integer primary key,
name text not null,
city text not null
);

select * from traders;

create table transactions(
trader_id integer  not null references traders(id),
year integer not null,
value integer not null
);

select * from transactions;

-- Insert some test data in theme:
insert into traders(id, name, city) values (111,'Andrei','Iasi');
insert into traders(id, name, city) values (222,'Emil','Bucuresti');
insert into traders(id, name, city) values (333,'Alex','Cluj');
insert into traders(id, name,city) values (444,'Maria','Cluj');
insert into traders(id, name,city) values (777,'Bogdan','Cluj');
insert into traders(id, name, city) values (555,'Vali','Suceava');

insert into transactions(trader_id,year,value) values (111,2005,20000);
insert into transactions(trader_id,year,value) values (444,2020,200000);
insert into transactions(trader_id,year,value) values (222,2015,90000);
insert into transactions(trader_id,year,value) values (111,2018,170000);
insert into transactions(trader_id,year,value) values (333,2010,10000000);
insert into transactions(trader_id,year,value) values (222,2018,110000);

-- The queries to solve rest of requirements:
select *
from transactions
where year = 2018
order by value;

select distinct city
from traders
order by city;

select *
from traders
where city ='Cluj'
order by name asc;

select name
from traders
order by name asc;

select count()
from traders
where city = 'Cluj';

update traders
set city = 'Iasi'
where city = 'Cluj';

select *
from transactions;

select trader_id, year, max(value)
from transactions;

select *
from transactions
order by value asc
limit 1;
