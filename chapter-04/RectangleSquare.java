// Section 4.6: the Rectangle / Square trap (Liskov Substitution Principle).
public class RectangleSquare {

    static class Rectangle {
        protected int w, h;
        void setWidth(int w)  { this.w = w; }
        void setHeight(int h) { this.h = h; }
        int area() { return w * h; }
    }

    static class Square extends Rectangle {   // "a square IS a rectangle"... in math
        @Override void setWidth(int w)  { this.w = w; this.h = w; }
        @Override void setHeight(int h) { this.w = h; this.h = h; }
    }

    static int stretch(Rectangle r) {         // written for ANY Rectangle
        r.setWidth(5);
        r.setHeight(4);
        return r.area();                      // the caller expects 20
    }

    public static void main(String[] args) {
        System.out.println("rectangle: " + stretch(new Rectangle()) + ", square: " + stretch(new Square()));
    }
}
