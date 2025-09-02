package com.mastery.oops.abstraction.withabstractclass;

public class AbstractClassExecute {
    public static void main(String[] args) {
        Shape circle = new Circle();
        Shape square = new Square();
        circle.describe(); // I am a shape
        circle.draw();     // Drawing Circle
        square.draw();     // Drawing Square
    }
}
