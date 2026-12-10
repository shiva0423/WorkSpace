package org.shiva.spring.a2_autowiring.classes;

import org.shiva.spring.a2_autowiring.interfaces.IShape;
import org.springframework.stereotype.Component;

@Component
public class Rectangle implements IShape {
    @Override
    public void area(int length, int breadth) {
        System.out.println("Area of Rectangle is " + length * breadth);
    }
}
