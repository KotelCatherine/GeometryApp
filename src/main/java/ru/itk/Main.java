package ru.itk;

public class Main {
    public static void main(String[] args) {

        Triangle triangle = new Triangle(5, 2, 6);
        System.out.println("Площадь треугольника: " + triangle.square());
        System.out.println("Периметр треугольника: " + triangle.perimeter());

        Circle circle = new Circle(3);
        System.out.println("Площадь круга: " + circle.square());
        System.out.println("Периметр круга: " + circle.perimeter());

        Rectangle rectangle = new Rectangle(5, 4);
        System.out.println("Площадь прямоугольника: " + rectangle.square());
        System.out.println("Периметр прямоугольника: " + rectangle.perimeter());

        Cube cube = new Cube(5);
        Sphere sphere = new Sphere(5);

        System.out.println("Объем куба: " + cube.getVolume());
        System.out.println("Площадь поверхности куба: " + cube.getSurfaceArea());

        System.out.println("Объем сферы: " + sphere.getVolume());
        System.out.println("Площадь поверхности сферы: " + sphere.getSurfaceArea());

        Cylinder cylinder = new Cylinder(5, 9);
        System.out.println("Объем цилиндра: " + cylinder.getVolume());
        System.out.println("Площадь поверхности цилиндра: " + cylinder.getSurfaceArea());

    }
}