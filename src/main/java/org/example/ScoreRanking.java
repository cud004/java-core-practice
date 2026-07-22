package org.example;

import java.util.Scanner;

public class ScoreRanking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten cua thi sinh: ");
        String name = sc.nextLine();

        System.out.print("Nhap so diem: ");
        double score = sc.nextDouble();

        if (score < 0 || score > 10) {
            System.out.println("Khong nam trong muc cho phep");
        } else if (score >= 8.5) {
            System.out.println(name + " duoc " + score + " diem va dat duoc sinh vien gioi");
        } else if (score >= 7) {
            System.out.println(name + " duoc " + score + " diem va dat duoc sinh vien kha");
        } else if (score >= 5) {
            System.out.println(name + " duoc " + score + " diem va duoc qua mon");
        } else {
            System.out.println(name +" duoc " + score + " diem rot mon");
        }
        sc.close();
    }
}
