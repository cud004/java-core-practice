package org.example;

import java.util.Scanner;

public class MenuPractice {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("===== MENU =====");
            System.out.println("==========");
            System.out.println("1. Say hello");
            System.out.println("2. Show current learning topic");
            System.out.println("0. Exit");
            System.out.print("Nhap lua chon: ");

            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Say hello");
                    break;
                case 2:
                    System.out.println("Show current learning topic");
                    break;
                    case 0:
                        System.out.println("Exit");
                        break;
                        default:
                            System.out.println("Invalid choice");
            }
            System.out.println();
        } while (choice != 0);

        sc.close();
    }
}
