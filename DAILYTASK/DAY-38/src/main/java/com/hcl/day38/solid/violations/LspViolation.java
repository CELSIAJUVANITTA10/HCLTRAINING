package com.hcl.day38.solid.violations;

// LSP violation: Square changes Rectangle's width/height behaviour.
public class LspViolation {
    static class Rectangle {
        protected int width, height;
        public void setWidth(int width) { this.width = width; }
        public void setHeight(int height) { this.height = height; }
        public int area() { return width * height; }
    }
    static class Square extends Rectangle {
        @Override public void setWidth(int width) { this.width = width; this.height = width; }
        @Override public void setHeight(int height) { this.width = height; this.height = height; }
    }
}
