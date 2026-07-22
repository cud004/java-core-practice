package org.example;

import java.util.Scanner;

public class TongSoChan {
    public static void main(String[] args) {
        System.out.print("Nhap n: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        System.out.println("Tong so chan tu 1 den n");
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        System.out.println(sum);
        sc.close();
    }
}
