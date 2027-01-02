package chapter6;

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Height: ");
        double height = sc.nextDouble();

        System.out.println(name);
        System.out.println(age);
        System.out.println(height);

    }
}
