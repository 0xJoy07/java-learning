package chapter8;

import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        // int marks1 = 85;
        // int marks2 = 90;
        // int marks3 = 78;
        // int marks4 = 95;
        // int marks5 = 88;

        // // 1.
        // System.out.println(marks[0]);
        // System.out.println(marks[2]);
        // System.out.println(marks[4]);

        // marks[1] = 100;
        // System.out.println(marks[1]);

        // System.out.println(marks.length);
        // // 2
        // int[] numbers = new int[5];

        // int[] marks = { 85, 90, 78, 95, 88 };

        // for(int i = 0; i < marks.length; i++){
        // System.out.println(marks[i]);
        // }

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Enter Marks: ");
            marks[i] = sc.nextInt();
        }

        System.out.println("\nMarks");

        for (int i = 0; i < marks.length; i++) {
            System.out.println(marks[i]);

        }

    }
}

// Array
// 2 ways declare
// 3. indexing
// 4. access
// 5. modify