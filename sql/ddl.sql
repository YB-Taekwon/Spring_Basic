drop table if exists member cascade;
create table member
(
    id   bigint auto_increment primary key,
    name varchar(255)
);