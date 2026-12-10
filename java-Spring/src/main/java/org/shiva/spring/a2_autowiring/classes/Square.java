package org.shiva.spring.a2_autowiring.classes;

import org.shiva.spring.a2_autowiring.interfaces.IShape;
import org.springframework.stereotype.Component;

@Component("squareObject")
public class Square implements IShape {
    @Override
    public void area(int length, int breadth) {
        System.out.println("Area of Square is " + length * length);
    }
}
