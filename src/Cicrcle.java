public class Cicrcle extends Shape{
   private static final double PI=3.14;
   private double a;

    public Cicrcle(double a) {
        this.a = a;
    }

    @Override
    public double getPerimeter() {
        return PI*2*a;
    }
}
