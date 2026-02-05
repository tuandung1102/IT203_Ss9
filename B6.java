import java.util.ArrayList;
import java.util.List;

abstract class Shape {
    public abstract double calculateArea();
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public String getInfo() {
        return "Hình tròn (r=" + radius + ")";
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public Rectangle(double side) {
        this.width = side;
        this.height = side;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    public String getInfo() {
        if (width == height) {
            return "Hình vuông (cạnh " + width + ")";
        }
        return "Hình chữ nhật (" + width + " x " + height + ")";
    }
}

public class B6 {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(5));
        shapes.add(new Rectangle(3, 4));
        shapes.add(new Rectangle(6));

        double totalArea = 0;
        int index = 1;

        System.out.println("Kết quả tính toán hình học:\n");

        for (Shape s : shapes) {
            double area = s.calculateArea();
            String info = "";

            if (s instanceof Circle) {
                info = ((Circle) s).getInfo();
            } else if (s instanceof Rectangle) {
                info = ((Rectangle) s).getInfo();
            }

            System.out.println(index + ". " + info + " - Diện tích: " 
                    + String.format("%.2f", area));
            totalArea += area;
            index++;
        }

        System.out.println("\n=> Tổng diện tích các hình: " 
                + String.format("%.2f", totalArea));
    }
}
