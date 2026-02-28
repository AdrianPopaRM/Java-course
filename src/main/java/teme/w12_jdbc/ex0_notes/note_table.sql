create table if not exists NOTES (
    DESCRIPTION varchar(200) not null unique,
    PRIORITY text check( PRIORITY in ('LOW', 'MEDIUM', 'HIGH')) not null,
    STATE text check( STATE in ('ACTIVE', 'COMPLETE')) not null,
    DUE_DATE date
)