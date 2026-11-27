/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



import java.util.Scanner;

public class RabbitProblem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of months: ");
        int months = scanner.nextInt();

        if (months <= 0) {

            System.out.println("Please enter a valid month.");

        } else {

            long[] rabbits = new long[months];

            rabbits[0] = 1;

            if (months >= 2) {
                rabbits[1] = 1;
            }

            for (int i = 2; i < months; i++) {

                rabbits[i] = rabbits[i - 1]
                        + rabbits[i - 2];
            }

            System.out.println(
                    "Number of rabbit pairs after "
                    + months + " months: "
                    + rabbits[months - 1]
            );
        }

        scanner.close();
    }
}
