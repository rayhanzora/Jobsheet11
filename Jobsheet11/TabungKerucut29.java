package Jobsheet11;

import java.util.Scanner;

public class TabungKerucut29 {
    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }
    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }
    static double luasPermukaanTabung(double r, double t) {
        double luasAlasTutup = 2 * luasLingkaran(r);
        double luasSelimut = 2 * Math.PI * r * t;
        return luasAlasTutup + luasSelimut;
    }
    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3.0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("=== MENU PERHITUNGAN TABUNNG KERUCUT ===");
            System.out.println("1. Volume Tabung");
            System.out.println("2. Luas Permukaan Tabung");
            System.out.println("3. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-3): ");
            pilihan = sc.nextInt();

            if (pilihan >= 1 && pilihan <= 3) {
                System.out.print("Masukkan jari jari (r): ");
                double r = sc.nextDouble();
                System.out.print("Masukkan tinggi (t): ");
                double t = sc.nextDouble();
                switch (pilihan) {
                    case 1:
                        System.out.println("Volume tabung: " + volumeTabung(r, t));
                        break;
                    case 2:
                        System.out.println("Luas permukaan tabung: " + luasPermukaanTabung(r, t));
                        break;
                    case 3:
                        System.out.println("Volume kerucut: " + volumeKerucut(r, t));
                        break;
                }
            } else if (pilihan != 0) {
                System.out.println("Pilihan tidak valid! silahkan pilih 0 - 3.");
            }
        } while (pilihan != 0);
        
        System.out.println("Program seleai. Terimakasih!");
        sc.close();
    }
}
