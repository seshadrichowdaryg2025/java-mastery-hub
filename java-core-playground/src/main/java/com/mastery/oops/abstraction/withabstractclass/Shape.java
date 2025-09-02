package com.mastery.oops.abstraction.withabstractclass;

public abstract class Shape {

    /**
     * Draws the shape.
     * Abstract method
     */
    abstract void draw();

    /**
     * Concrete method
     */
    void describe() {
        System.out.println("I am a shape");
    }
}
