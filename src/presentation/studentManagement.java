package presentation;

import business.studentBusiness;
import entity.Students;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class studentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("********Quản lý sinh viên***********");
            System.out.println("1. Danh sách sinh viên  ");
            System.out.println("2. Thêm mới sinh viên ");
            System.out.println("3. Cập nhật sinh viên ");
            System.out.println("4. Xóa sinh viên ");
            System.out.println("5. Tìm kiếm sinh viên theo tên ");
            System.out.println("6. Thống kê số lượng sinh viên trong khoảng tuổi a-b (a,b nhập từ bàn phím)");
            System.out.println("7. Thống kê số lượng sinh viên theo giới tính");
            System.out.println("8. Sắp xếp sinh viên theo tuổi tăng dần ");
            System.out.println("Lựa chọn của bạn ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    displayListStudent();
                    break;
                case 2:
                    createStudent(sc);
                    break;
                case 3:
                    updateStudent(sc);
                    break;
                case 4:
                    deleteStudent(sc);
                    break;
                case 5:
                    findStudentByName(sc);
                    break;
                case 6:
                    getStudentByCountAge(sc);
                    break;
                case 7:
                    getCountGenderStudent(sc);
                    break;
                case 8:
                    sortStudentByAgeASC();
                    break;
                case 9:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng chọn từ 1 đến 8");
            }
        } while (true);
    }

    public static void displayListStudent() {
        List<Students> student = studentBusiness.findAll();
        student.forEach(System.out::println);
    }

    public static void createStudent(Scanner sc) {
        System.out.println("Nhập thông tin sinh viên cần thêm mới : ");
        Students student = new Students();
        student.inputData(sc);
        boolean result = studentBusiness.createStudent(student);
        if (result) {
            System.out.println("Thêm mới thành công ! ");
        } else {
            System.err.println("Có lỗi trong quá trình thêm mới !");
        }
    }

    public static void updateStudent(Scanner sc) {
        System.out.println("Nhập mã sinh viên cần cập nhật : ");
        int studentID = Integer.parseInt(sc.nextLine());
        Students student = studentBusiness.findStudentByID(studentID);
        if (student != null) {
            boolean isExit = true;
            do {
                System.out.println("1. Cập nhật tên sinh viên :");
                System.out.println("2. Cập nhật tuổi sinh viên :");
                System.out.println("3. Cập nhật địa chỉ sinh viên :");
                System.out.println("4. Cập nhật giới tính sinh viên :");
                System.out.println("5. Thoát");
                System.out.println("Nhập vào lựa chọn của bạn");
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.println("Nhập vào tên mới của sinh viên : ");
                        student.setStudentName(sc.nextLine());
                        break;
                    case 2:
                        System.out.println("Nhập vào tuổi mới của sinh viên : ");
                        student.setStudentAge(Integer.parseInt(sc.nextLine()));
                        break;
                    case 3:
                        System.out.println("Nhập vào địa chỉ mới của sinh viên : ");
                        student.setStudentAdress(sc.nextLine());
                        break;
                    case 4:
                        System.out.println("Nhập vào giới tính mới của sinh viên ((Nam nhập 1) or 2(Nữ nhập 2)");
                        student.setStudentGender(Boolean.parseBoolean(sc.nextLine()));
                        break;
                    case 5:
                        isExit = false;
                        break;
                    default:
                        System.out.println("Vui lòng chọn từ 1 đến 4");
                }
                boolean result = studentBusiness.updateStudent(student);
                if (result) {
                    System.out.println("Cập nhật thành công : ");
                } else {
                    System.err.println("Có lỗi trong quá trình cập nhật : ");
                }
            } while (isExit);

        } else {
            System.err.println("Mã sinh viên không tồn tại !!!");
        }
    }

    public static void deleteStudent(Scanner sc) {
        System.out.println("Nhập vào mã sinh viên muốn xóa : ");
        int studentID = Integer.parseInt(sc.nextLine());
        Students student = studentBusiness.findStudentByID(studentID);
        if (student != null) {
            boolean result = studentBusiness.deleteStudent(studentID);
            if (result) {
                System.out.println("Xóa sinh viên thành công ");
            } else {
                System.err.println("Xóa sinh viên không thành công !");
            }
        } else {
            System.err.println("Mã sinh viên không tồn tại");
        }
    }

    public static void findStudentByName(Scanner sc) {
        System.out.println("Nhập vào thên sinh viên cần tìm : ");
        String studentName = sc.nextLine();
        List<Students> listStudent = studentBusiness.findStudentBYName(studentName);
        if (listStudent != null) {
            System.out.println("Kết quả tìm kiếm : ");
            listStudent.forEach(System.out::println);
        } else {
            System.err.println("Không tìm thấy tên sinh viên !!!");
        }
    }

    public static void getStudentByCountAge(Scanner sc) {

        try {
            System.out.println("Nhập vào số tuổi a : ");
            int aAge = Integer.parseInt(sc.nextLine());
            System.out.println("Nhập vào số tuổi b : ");
            int bAge = Integer.parseInt(sc.nextLine());
            if (aAge > bAge) {
                System.err.println("Tuổi a phải nhỏ hơn hoặc bằng b !!!");
                return;
            }

            int total = studentBusiness.getCountAgeStudent(aAge, bAge);
            System.out.println("Số lượng sinh viên có độ tuổi từ : " + aAge + " đến " + bAge + " là : " + total);
        } catch (Exception e) {
            System.err.println("Vui lòng nhập số tuổi hợp lệ !!!");
        }
    }

    public static void getCountGenderStudent(Scanner sc) {
        System.out.println("Chọn giới tính : 1 - Nam or 0 - Nữ");
        int choice = Integer.parseInt(sc.nextLine());
        boolean gender = (choice == 1);
        int total = studentBusiness.getCountStudentByGender(gender);
        System.out.println("Số lượng sinh viên : " + total);
    }

    public static void sortStudentByAgeASC() {
        List<Students> listStudent = studentBusiness.sortStudentByAge();
        if (listStudent != null && !listStudent.isEmpty()) {
            System.out.println("Danh sách sinh viên theo tuổi tăng dần là : ");
            listStudent.forEach(System.out::println);
        } else {
            System.err.println("Danh sách trống !");
        }
    }

}
