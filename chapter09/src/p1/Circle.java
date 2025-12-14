import java.util.Scanner;

public class Circle
{

    double radius;
    Circle()
    {
        radius = 1;
    }

    Circle(double radius)
    {
        this.radius = radius;
    }

    double getArea()
        {
        return radius * radius * Math.PI;
        }
        double getPerimeter()
        {
        return 2 * radius * Math.PI;
        }

    public void setRadius(double radius) {
        this.radius = radius;
    }


}
