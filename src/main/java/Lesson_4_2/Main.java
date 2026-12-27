package Lesson_4_2;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5, "красный", "чёрный"),
                new Rectangle(4, 6, "синий", "белый"),
                new Triangle(3, 4, 5, "зелёный", "жёлтый")
        };

        for (Shape shape : shapes) {
            shape.printInfo();
        }
    }
}