package Jobsheet11;

import java.util.Scanner;

public class HitungBalok29 {
        Scanner input = new Scanner(System.in);
       static int hitungLuas(int pjg, int lb){
        return pjg * lb;
    }
        static int hitungVolume(int tinggi, int a, int b){
        return hitungLuas(a, b * tinggi);
    }
        static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t;
        for (int i = 1; i <= 3; i++) {
            System.out.println("--- Balok ke-" + i + " ---");
            System.out.println("Masukkan panjang");
            p = input.nextInt();
            System.out.println("Masukkan lebar");
            l = input.nextInt();
            System.out.println("Masukkan tinggi");
            t = input.nextInt();
            
            System.out.println("Volume balok ke-" + i + ": " + hitungVolume(t, p, l));
            System.out.println("Luas permukaan balok ke-" + i + ": " + hitungLuasPermukaanBalok(p, l, t));
        }
        input.close();
    }
}
