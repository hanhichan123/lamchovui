CREATE DATABASE qlsv_lamthem;
USE qlsv_lamthem;

CREATE TABLE students
(
    studen_id      INT PRIMARY KEY AUTO_INCREMENT,
    student_name   VARCHAR(100),
    student_age    INT,
    student_adress VARCHAR(150),
    student_gender bit
);


-- lấy thông tin sinh viên

DELIMITER $$
CREATE PROCEDURE find_all()
BEGIN
    SELECT * FROM students;
end $$
DELIMITER ;
CALL find_all();
-- Thêm mới sinh viên

DELIMITER $$
CREATE PROCEDURE add_student(
    IN
        in_studentName VARCHAR(100),
    in_studentAge INT,
    in_studentAdress VARCHAR(150),
    in_studentGender BIT
)
BEGIN
    INSERT INTO students(student_name, student_age, student_adress, student_gender)
        VALUE (in_studentName, in_studentAge, in_studentAdress, in_studentGender);
end $$
DELIMITER ;

-- cập nhật sinh viên

DELIMITER $$
CREATE PROCEDURE update_student(
    IN
        in_studentID INT,
    in_studentName VARCHAR(100),
    in_studentAge INT,
    in_studentAdress VARCHAR(150),
    in_studentGender BIT
)
BEGIN
    UPDATE students
        SET student_name = in_studentName,
            student_age = in_studentAge,
            student_adress = in_studentAdress,
            student_gender = in_studentGender
    WHERE studen_id = in_studentID;
end $$
DELIMITER ;

-- xóa sinh viên
DELIMITER $$
CREATE PROCEDURE delete_student(
    IN in_studentID INT
)
BEGIN
    DELETE FROM students WHERE studen_id = in_studentID;
end $$
DELIMITER ;

-- Thống kê số lượng sinh viên trong khoảng tuổi a-b (a,b nhập từ bàn phím)
-- INPUT : KHÔNG
-- OUTPUT : sinh viên trong độ tuổi từ a - b
-- --> tổng số sinh viên trong độ tuổi a -> b
-- sủ dụng count

DELIMITER $$
CREATE PROCEDURE get_countStudent_by_Age(
    from_studentAge INT,
    to_studentAge INT,
    OUT
    count_students INT
)
BEGIN
    SELECT COUNT(s.studen_id)
    INTO count_students
    FROM students s
    WHERE s.student_age BETWEEN from_studentAge AND to_studentAge;
end $$
DELIMITER ;

-- Thống kê số lượng sinh viên theo giới tính
-- INPUT : KHÔNG
-- OUTPUT : SÔ LƯỢNG SINH VIÊN THEO GIOI TÍNH


DELIMITER $$
CREATE PROCEDURE get_countStudent_by_gender(
    IN in_studentGender FLOAT,
    OUT count_student INT
)
BEGIN
    SELECT COUNT(s.studen_id)
    INTO count_student
    FROM  students S WHERE student_gender = in_studentGender;
end $$
DELIMITER ;

-- Sắp xếp sinh viên theo tuổi tăng dần (Viết procedure dùng order by để sắp xêp)
-- INPUT : KHÔNG
-- OUT : DANH SÁCH SINH VIÊN SẮP XẾP THEO TUỔI TĂNG DẦN

DELIMITER $$
CREATE PROCEDURE sortStudent_By_Age()
BEGIN
    SELECT * FROM students
        ORDER BY  student_age ASC;
end $$
DELIMITER ;

