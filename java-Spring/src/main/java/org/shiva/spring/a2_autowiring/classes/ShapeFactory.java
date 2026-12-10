package org.shiva.spring.a2_autowiring.classes;

import org.shiva.spring.a2_autowiring.interfaces.IShape;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class ShapeFactory {

    @Autowired
    private IShape squareObject;   // This is AutoWired by name. Same name as the bean name i.e squ is the bean of Square class

    @Autowired
    @Qualifier("rectangle")
    IShape rectangle;  // This is AutoWired by type.

    IShape triangle;

    // For Constructor based DI Autowired is not required as it is implicit.
    public ShapeFactory(@Qualifier("triangle") IShape triangle) { // This is AutoWired by Constructor
        this.triangle = triangle;
    }

    public void printArea(String choice, int length, int breadth) {
        switch (choice) {
            case "square":
                squareObject.area(length, breadth);
                break;
            case "rectangle":
                rectangle.area(length, breadth);
                break;
            case "triangle":
                triangle.area(length, breadth);
                break;
            default:
                System.out.println("Invalid choice");
        }
    }

}
