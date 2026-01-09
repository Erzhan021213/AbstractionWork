public class Pentagon extends Shape{
    private double c;

    public Pentagon(double c) {
        this.c = c;
    }

    @Override
    public double getPerimeter() {
        return 5*c;
    }
}
