public class Octagon extends Shape {
private double a;

    public Octagon(double a) {
        this.a = a;
    }

    @Override
    public double getPerimeter() {
        return 8*a;
    }
}

