void main() {
    Shape octagon = new Octagon(8);
    Shape pentagon = new Pentagon(5);
    Shape circle = new Cicrcle(5);
    Shape square = new Square(10);
    Shape rectangle = new Rectangle(2,6);

    System.out.println(octagon.getPerimeter());
    System.out.println(pentagon.getPerimeter());
    System.out.println(circle.getPerimeter());
    System.out.println(square.getPerimeter());
    System.out.println(rectangle.getPerimeter());
}
