package classes;

import interfaces.Human;

public class Student implements Human {

    private int studentId;
    private String name;
    private String address;
    private int age;
    private String status;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    private String password;

    public Student(int studentId, String name, String address, int age, String status, String password){
        this.studentId = studentId;
        this.name = name;
        this.address = address;
        this.age = age;
        this.status = status;
        this.password = password;
    }

    @Override
    public void sleep() {
        System.out.println("Student is sleeping");
        status = "Sleeping";
    }

    @Override
    public void work() {
        System.out.println("Student is working");
        status = "Working";
    }

    @Override
    public void eat() {
        System.out.println("Student is eating");
        status = "Eating";

    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
