package org.shiva.spring.a1_constructor_based_di.classes;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@PropertySource("classpath:application.properties")
public class Student {

    private String studentName;
    private Integer studentId;
    private String studentCity;
    private Department department;


    public Student(Department department) {  // Construction-based DI
        this.department = department;
    }

    public String getStudentName() {
        return studentName;
    }

    @Value("${student.name}")
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Integer getStudentId() {
        return studentId;
    }

    @Value("${student.id}")
    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public String getStudentCity() {
        return studentCity;
    }

    @Value("${student.city}")
    public void setStudentCity(String studentCity) {
        this.studentCity = studentCity;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentName='" + studentName + '\'' +
                ", studentId=" + studentId +
                ", studentCity='" + studentCity + '\'' +
                ", department=" + department +
                '}';
    }
}
