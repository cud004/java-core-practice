package org.example;

import java.util.Scanner;

public class BangCuuChuong {
    public static void main(String[] args) {
        System.out.print("Nhap so: ");
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        if (n < 1) {
            System.out.println("So phai lon hon 0");
        } else {
            System.out.println("Bang cuu chuong cua" + n + " tu 1 den 10");
            for (int i = 1; i <= 10; i++) {
                System.out.println(n + " * " + i + " = " + (n * i));
            }
        }
        sc.close();
    }
}
