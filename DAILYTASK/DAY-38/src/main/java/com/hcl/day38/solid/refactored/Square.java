package com.hcl.day38.solid.refactored;

public record Square(int side) implements Shape {
    @Override public int area() { return side * side; }
}
