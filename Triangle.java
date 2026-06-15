import java.lang.*;
import java.util.Scanner;

public class Triangle
{
    public static void main(String[] args)
    {
        double degrees;
        double sideA;
        double sideB;
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Enter the Side A: ");
        sideA = keyboard.nextDouble();

        System.out.println("Enter the Side B: ");
        sideB = keyboard.nextDouble();

        System.out.println("Enter the Angle: ");
        degrees = keyboard.nextDouble();


        double radians = Math.toRadians(degrees);

        TrigMath obj = new TrigMath(sideA, sideB, radians);
        System.out.println("Side C is: " + obj.LawOfCos());
    }
}

class TrigMath
{
    private double A;
    private double B;
    private double angle;
    public  double result;
    public  double LawOfCos;

    public TrigMath(double A, double B, double angle)
    {
        this.A = A;
        this.B = B;
        this.angle = angle;
    }

    public double LawOfCos()
    {
        result = Math.pow(A,2.0) + Math.pow(B,2.0) - 2 * A * B * Math.cos(angle);

        return Math.sqrt(result);
    }
}