drop table if exists students;

create table students (
    id bigint auto_increment primary key,
    nom varchar(100) not null,
    cognom varchar(100) not null,
    age int default 0,
    course varchar(100) not null,
    anyo int default 0
);