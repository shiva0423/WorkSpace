package org.shiva.spring.a2_autowiring.main;

import org.shiva.spring.a2_autowiring.classes.ShapeFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class ShapeMain {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext("org.shiva.spring.a2_autowiring");
        ShapeFactory factory = context.getBean("shapeFactory", ShapeFactory.class);
        factory.printArea("square", 3, 4);
        factory.printArea("triangle", 3, 4);
        factory.printArea("rectangle", 4, 5);
        /**
         * Output:
         * Area of Square is 9
         * Area of Triangle is 6
         * Area of Rectangle is 20
         * **/

    }
}
