import java.util.Scanner;

class WrongAge extends Exception {
    public WrongAge(String message) {
        super(message);
    }
}

class Father {
    int fatherAge;

    Father(int age) throws WrongAge {
        if (age < 0) {
            throw new WrongAge("Father's age cannot be negative");
        }
        fatherAge = age;
        System.out.println("Father's age set to: " + fatherAge);
    }
}

class Son extends Father {
    int sonAge;

    Son(int fatherAge, int sonAge) throws WrongAge {
        super(fatherAge);

        if (sonAge >= fatherAge) {
            throw new WrongAge("Son's age must be less than Father's age");
        }
        if (sonAge < 0) {
            throw new WrongAge("Son's age cannot be negative");
        }

        this.sonAge = sonAge;
        System.out.println("Son's age set to: " + sonAge);
    }
}

public class InheritanceExceptionDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter father's age: ");
            int fAge = sc.nextInt();

            System.out.print("Enter son's age: ");
            int sAge = sc.nextInt();

            Son s = new Son(fAge, sAge);
            System.out.println("Object created successfully!");

        } catch (WrongAge e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        sc.close();
    }
}
