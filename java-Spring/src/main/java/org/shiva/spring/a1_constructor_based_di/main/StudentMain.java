package org.shiva.spring.a1_constructor_based_di.main;

import org.shiva.spring.a1_constructor_based_di.classes.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class StudentMain {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext("org.shiva.spring.a1_constructor_based_di");
        Student student = context.getBean("student", Student.class);
        System.out.println(student);
        /**
         * Student{studentName='Shiva', studentId=20, studentCity='Bengalore', department=Department{id=null, deptName='CSE', deptHead='RadhaKrishna'}}
         * **/
    }
}
