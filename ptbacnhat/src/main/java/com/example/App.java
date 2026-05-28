package com.example;

public class App {

    public static String giaiPhuongTrinhBacNhat(double a, double b) {
        if (a == 0 && b == 0) {
            return "Phuong trinh vo so nghiem";
        }

        if (a == 0 && b != 0) {
            return "Phuong trinh vo nghiem";
        }

        double x = -b / a;
        return "Phuong trinh co nghiem x = " + x;
    }

    public static void main(String[] args) {
        System.out.println("Giai phuong trinh bac 1: ax + b = 0");

        System.out.println("TH1: 2x + 4 = 0");
        System.out.println(giaiPhuongTrinhBacNhat(2, 4));

        System.out.println("TH2: 0x + 5 = 0");
        System.out.println(giaiPhuongTrinhBacNhat(0, 5));

        System.out.println("TH3: 0x + 0 = 0");
        System.out.println(giaiPhuongTrinhBacNhat(0, 0));
    }
}