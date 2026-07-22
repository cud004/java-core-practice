package org.example;

import java.util.Scanner;

public class LoopPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so n");
        int n = sc.nextInt();

        System.out.println("In số từ 1 đến n");
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }
        sc.close();
    }
}
