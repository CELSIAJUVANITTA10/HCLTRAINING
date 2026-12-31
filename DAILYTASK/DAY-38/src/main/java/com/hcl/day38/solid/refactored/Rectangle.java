package com.hcl.day38.solid.refactored;

public record Rectangle(int width, int height) implements Shape {
    @Override public int area() { return width * height; }
}
