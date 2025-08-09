CREATE SCHEMA IF NOT EXISTS student_management;

CREATE TABLE IF NOT EXISTS student_management.t_university
(
    id serial primary key,
    c_name varchar(100) not null check ( length(trim(c_name)) > 0 ),
    c_city varchar(30) not null check ( length(trim(c_city)) > 0 )
);

CREATE TABLE IF NOT EXISTS student_management.t_student
(
    id serial primary key,
    c_name varchar(50) not null check ( length(trim(c_name)) > 0 ),
    c_surname varchar(50) not null check ( length(trim(c_surname)) > 0 ),
    c_age int not null check ( c_age between 0 and 100),
    c_course int not null check ( c_course between 1 and 5),
    c_university_id int not null,
    constraint fk_student_university
        foreign key (c_university_id) references student_management.t_university(id)
);

CREATE TABLE IF NOT EXISTS student_management.t_achievement
(
    id serial primary key,
    c_name varchar(50) not null check ( length(trim(c_name)) > 0 )
);

CREATE TABLE IF NOT EXISTS student_management.t_student_achievement
(
    c_student_id int not null ,
    c_achievement_id int not null ,
    primary key (c_student_id, c_achievement_id),
    constraint fk_student_achievement_student
        foreign key (c_student_id) references student_management.t_student(id),
    constraint fk_student_achievement_achievement
        foreign key (c_achievement_id) references student_management.t_achievement(id)
);

CREATE TABLE IF NOT EXISTS student_management.t_project
(
    id serial primary key,
    c_name varchar(50) not null check ( length(trim(c_name)) > 0 ),
    c_student_id int not null,
    constraint fk_project_student
        foreign key (c_student_id) references student_management.t_student(id)
);

create index if not exists idx_student_university on student_management.t_student(c_university_id);
create index if not exists idx_student_achievement_achievement on student_management.t_student_achievement(c_achievement_id);
create index if not exists idx_project_student on student_management.t_project(c_student_id);
-- индекс на fk_student_achievement_student уже есть, т.к. там создается primary key (c_student_id, c_achievement_id)