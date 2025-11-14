//5.
class Rectangle {
    double length;
    double width;

    double calculateArea() {
        return length * width;
    }
}

public class Num5 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.length = 5;
        r.width = 3;

        System.out.println("Area = " + r.calculateArea());
    }
}
