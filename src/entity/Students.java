package entity;

import java.util.Scanner;

public class Students {
    private int studentId;
    private String studentName;
    private int studentAge;
    private String studentAdress;
    private boolean studentGender;

    public Students() {
    }

    public Students(int studentId, String studentName, int studentAge, String sudentAdress, boolean studentGender) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentAge = studentAge;
        this.studentAdress = sudentAdress;
        this.studentGender = studentGender;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getStudentAge() {
        return studentAge;
    }

    public void setStudentAge(int studentAge) {
        this.studentAge = studentAge;
    }

    public String getStudentAdress() {
        return studentAdress;
    }

    public void setStudentAdress(String sudentAdress) {
        this.studentAdress = sudentAdress;
    }

    public boolean getStudentGender() {
        return studentGender;
    }

    public void setStudentGender(boolean studentGender) {
        this.studentGender = studentGender;
    }
    public void inputData (Scanner sc) {
        System.out.println("Nhập vào tên sinh viên : ");
        this.studentName = sc.nextLine();
        System.out.println("Nhập vào tuổi sinh viên : ");
        this.studentAge = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập vào địa chỉ : ");
        this.studentAdress = sc.nextLine();
        System.out.println("Nhập vào giới tính : ");
        this.studentGender = Boolean.parseBoolean(sc.nextLine());

    }

    @Override
    public String toString() {
        return
                "Mã sinh viên : " + studentId +
                ", Tên sinh viên : '" + studentName + '\'' +
                ", Tuổi : " + studentAge +
                ", Địa chỉ : '" + studentAdress + '\'' +
                ", Giới tính : " + (studentGender? "Nam": "Nữ");
    }
}
