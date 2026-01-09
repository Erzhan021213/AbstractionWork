public class Square extends Shape {
    public double a;

    public Square(double a) {
        this.a = a;
    }

    @Override
    public double getPerimeter() {
        return 4*a;
    }
}
