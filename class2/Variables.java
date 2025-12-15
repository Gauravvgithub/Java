package class2;

import java.util.Scanner;

public class Variables {
    public static void main(String[] args) {
        // variable declaration

        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println("The sum of a and b is: " + sum);

        int difference = b - a;
        System.out.println("The difference of b and a is: " + difference);

        int mul = a * b;
        System.out.println("The multiplication of a and b is: " + mul);

        int div = b / a;
        System.out.println("The division of b by a is: " + div);

        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println("Enter first number: " + name);

        Scanner additionScanner = new Scanner(System.in);
        int num1 = additionScanner.nextInt();
        int num2 = additionScanner.nextInt();
        int calculate = num1 + num2;
        System.out.println("The sum of num1 and num2 is: " + calculate);
    }
}
