package Jobsheet11;

import java.util.Scanner;

public class RekapLaundry29 {
    static void inputDataCucian(int[][] data, String[] layanan, String[] hari) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Input berat cucian untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < hari.length; j++) {
                System.out.print("  Hari " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void tampilTabel(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.println("=== TABEL REKAP DATA BERAT CUCIAN ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Layanan: " + layanan[i] + " (Rp" + harga[i] + "/kg)");
            for (int j = 0; j < hari.length; j++) {
                System.out.println("- " + hari[j] + ": " + data[i][j] + " kg");
            }
        }
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int i = 0; i < data[idxLayanan].length; i++) {
            total += data[idxLayanan][i];
        }
        return total;
    }
    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int indeksTertinggi =0;
        int beratTertinggi = totalPerLayanan(data, 0);
        for (int i = 1; i < layanan.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > beratTertinggi) {
                beratTertinggi = totalSekarang;
                indeksTertinggi = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi adalah " + layanan[indeksTertinggi] + " sebesar "+ beratTertinggi + " kg");
    }
    static int hariTersibuk(int[][] data) {
       int indeksHariTersibuk = 0;
       int beratTerbesar = 0;

        for (int j = 0; j < data[0].length; j++) { //mulai dari senin
            int totalHariIni = 0;
            for (int i = 0; i < data.length; i++) {
                totalHariIni += data[i][j];
            }

            if (totalHariIni > beratTerbesar) {
                beratTerbesar = totalHariIni;
                indeksHariTersibuk = j;
            }
        }
        return indeksHariTersibuk;
    }
    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("=== PENDAPATAN LAUNDRY SELAMA 6 HARI ===");
        int totalSemua = 0;

        for (int i = 0; i < layanan.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];
            totalSemua = totalSemua + pendapatan;

            System.out.println("- " + layanan[i] + " (" + totalBerat + " kg x Rp" + harga[i] + ") = Rp" + pendapatan);
        }

        System.out.println("Total Pendapatan Keseluruhan: Rp" + totalSemua);
    }
    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga ={6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

        int[][] dataCucian = new int[4][6];

        inputDataCucian(dataCucian, layanan, hari);
        tampilTabel(dataCucian, layanan, harga, hari);
        tampilLayananTertinggi(dataCucian, layanan);

        int hariSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk adalah hari " + hari[hariSibuk]); 

        tampilPendapatan(dataCucian, layanan, harga);
    }
}
