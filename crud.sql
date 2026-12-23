create database sandesh;
show databases;
use sandesh;

CREATE TABLE student (student_id INT PRIMARY KEY,
    student_name VARCHAR(50),marks int(10));
INSERT INTO student VALUES
(1, 'Sandesh', 78),
(2, 'Rahul', 68),
(3, 'Amit', 86),
(4,"shreyas",95),(5,"aditya",86);
    select  * from student;
update student set student_name="Rahul" where student_id=1;   
    drop table student;
    