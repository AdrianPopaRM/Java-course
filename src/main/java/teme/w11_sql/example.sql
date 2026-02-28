PRAGMA foreign_keys = ON;

select "hello world!"

create table users (
    id integer primary key,
    name text not null,
    email text
);

create table preferences (
user_id integer unique references users(id),
ui_color text not null
);

--drop table preferences;

select * from  users;
select * from  preferences;

insert into users (id, name) values (1, 'Andrei');
insert into users (id, name, email) values (2, 'Bogdan', 'bog@.gmail.com');
insert into users (id, name) values (3, 'Cristi');
insert into users (id, name) values (4, 'Dan');

update users set email='andrei@gmail.com' where id = 1;

delete from users where email is null;

insert into preferences (user_id, ui_color) values (9, 'red');
delete from preferences where user_id=9;

