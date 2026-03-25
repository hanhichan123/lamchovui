package business;

import entity.Students;
import util.ConnectionDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class studentBusiness {
    public static List<Students> findAll() {
        Connection conn = null;
        CallableStatement stmt = null;
        List<Students> listStudent = null;
        try {
            // mở kết nối
            conn = ConnectionDB.openConnection();
            // quản lý transaction, thiết lập setAutocommit = fasle
            conn.setAutoCommit(false);
            // Khởi tạo đối tượng stmt
            stmt = conn.prepareCall("{call find_all()}");
            // thực hiện procedure
            ResultSet rs = stmt.executeQuery();
            // nếu thành công commit transaction
            conn.commit();
            // xử lý dữ liệu trả về từ DB
            listStudent = new ArrayList<>();
            while (rs.next()) {
                Students student = new Students();
                student.setStudentId(rs.getInt("studen_id"));
                student.setStudentName(rs.getString("student_name"));
                student.setStudentAge(rs.getInt("student_age"));
                student.setStudentAdress(rs.getString("student_adress"));
                student.setStudentGender(rs.getBoolean("student_gender"));
                listStudent.add(student);
            }
        } catch (Exception ex) {
            try {
                conn.rollback();

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            ex.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return listStudent;
    }

    public static boolean createStudent(Students student) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{call add_student(?,?,?,?)}");
            stmt.setString(1, student.getStudentName());
            stmt.setInt(2, student.getStudentAge());
            stmt.setString(3, student.getStudentAdress());
            stmt.setBoolean(4, student.getStudentGender());
            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return false;
    }

    // lấy thông tin sinh viên bằng mã sinh viên
    public static Students findStudentByID(int studentId) {
        Connection conn = null;
        CallableStatement stmt = null;
        Students student = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{call find_student_By_ID(?)}");
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                student = new Students();
                student.setStudentId(rs.getInt("studen_id"));
                student.setStudentName(rs.getString("student_name"));
                student.setStudentAge(rs.getInt("student_age"));
                student.setStudentAdress(rs.getString("student_adress"));
                student.setStudentGender(rs.getBoolean("student_gender"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return student;

    }

    // cập nhật thông tin sinh viên
    public static boolean updateStudent(Students student) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{call update_student(?,?,?,?,?)}");
            stmt.setInt(1, student.getStudentId());
            stmt.setString(2, student.getStudentName());
            stmt.setInt(3, student.getStudentAge());
            stmt.setString(4, student.getStudentAdress());
            stmt.setBoolean(5, student.getStudentGender());
            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return false;
    }

    // xóa sinh viên
    public static boolean deleteStudent(int studentId) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{call delete_student(?)}");
            stmt.setInt(1, studentId);
            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return false;
    }

    //Tìm kiếm sinh viên theo tên
    public static List<Students> findStudentBYName(String studentName) {
        Connection conn = null;
        CallableStatement stmt = null;
        List<Students> listStudent = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{call  find_student_By_Name(?)}");
            stmt.setString(1, studentName);
            ResultSet rs = stmt.executeQuery();
            listStudent = new ArrayList<>();
            while (rs.next()) {
                Students student = new Students();
                student.setStudentId(rs.getInt("studen_id"));
                student.setStudentName(rs.getString("student_name"));
                student.setStudentAge(rs.getInt("student_age"));
                student.setStudentAdress(rs.getString("student_adress"));
                student.setStudentGender(rs.getBoolean("student_gender"));
                listStudent.add(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return listStudent;
    }

    //Thống kê số lượng sinh viên trong khoảng tuổi a-b (a,b nhập từ bàn phím)")
    public static int getCountAgeStudent(int a, int b) {
        Connection conn = null;
        CallableStatement stmt = null;
        int count = 0;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{call get_countStudent_by_Age(?,?,?)}");
            stmt.setInt(1, a);
            stmt.setInt(2, b);
            stmt.registerOutParameter(3, java.sql.Types.INTEGER);
            stmt.execute();
            count = stmt.getInt(3);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return count;
    }

    //Thống kê số lượng sinh viên theo giới tính :
    public static int getCountStudentByGender(boolean gender) {
        Connection conn = null;
        CallableStatement stmt = null;
        int result = 0;

        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{call get_countStudent_by_gender(?,?)}");
            stmt.setBoolean(1, gender);
            stmt.registerOutParameter(2,java.sql.Types.INTEGER);
            stmt.execute();
            result = stmt.getInt(2);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return result;
    }

    // sắp xếp sinh viên theo tuổi tăng dần
    public static List<Students> sortStudentByAge() {
        Connection conn = null;
        CallableStatement stmt = null;
        List<Students> listStudent = null;
        try {
            conn = ConnectionDB.openConnection();
            stmt = conn.prepareCall("{call sortStudent_By_Age()}");
            ResultSet rs = stmt.executeQuery();
            listStudent = new ArrayList<>();
            while (rs.next()) {
                Students student = new Students();
                student.setStudentId(rs.getInt("studen_id"));
                student.setStudentName(rs.getString("student_name"));
                student.setStudentAge(rs.getInt("student_age"));
                student.setStudentAdress(rs.getString("student_adress"));
                student.setStudentGender(rs.getBoolean("student_gender"));
                listStudent.add(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, stmt);
        }
        return listStudent;
    }


}


