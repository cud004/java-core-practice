package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap ten cua ban:");
        String name = sc.nextLine();

        System.out.println("Nhap tuoi cua ban:");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Que quan:");
        String hometown = sc.next();

        System.out.println("Kinh nghiem lam Java:");
        int year = sc.nextInt();

        System.out.println("Muc luong mong muon:");
        double money = sc.nextDouble();

        System.out.println("Xin chào, tôi tên là " + name);
        System.out.println("Tôi " + age + " tuổi, quê ở " + hometown);
        System.out.println("Tôi đang học javabackend " + year + " năm và mong muốn mức lương " + money);
        sc.close();
    }
}