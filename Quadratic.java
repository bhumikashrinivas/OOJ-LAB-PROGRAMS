import java.util.Scanner;

public class Quadratic {
    public static void main(String[] args) {
        System.out.println("Name:BHUMIKA SHRINIVAS TELI\nUSN:1BM24CS072");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        double a = sc.nextDouble();

        System.out.print("Enter value of b: ");
        double b = sc.nextDouble();

        System.out.print("Enter value of c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Not a quadratic equation (a cannot be 0).");
        } else {

            double d = (b * b) - (4 * a * c);

            if (d > 0) {
                double x1 = (-b + Math.sqrt(d)) / (2 * a);
                double x2 = (-b - Math.sqrt(d)) / (2 * a);

                System.out.println("Two real solutions:");
                System.out.println("x1 = " + x1);
                System.out.println("x2 = " + x2);

            } else if (d == 0) {
                double x = -b / (2 * a);

                System.out.println("One real solution:");
                System.out.println("x = " + x);

            } else {
                System.out.println("No real solutions since d < 0.");
            }
        }

        sc.close();
    }
}
