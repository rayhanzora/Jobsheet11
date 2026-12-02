package Jobsheet11;

import java.util.Scanner;

public class RekapLaundry29 {
    static void inputDataCucian(int[][] data, String[] layanan, int jmlHari) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Input berat cucian untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < jmlHari; j++) {
                System.out.print("  Hari ke- " + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    static void tampilTabel(int[][] data, String[] layanan, int[] harga, int jmlHari) {
        System.out.println("=== TABEL REKAP DATA BERAT CUCIAN ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Layanan: " + layanan[i] + " (Rp" + harga[i] + "/kg)");
            for (int j = 0; j < jmlHari; j++) {
                System.out.println("- Hari ke-" + (j + 1) + ": " + data[i][j] + " kg");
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
    static int hariTersibuk(int[][] data, int jmlHari) {
       int indeksHariTersibuk = 0;
       int beratTerbesar = 0;

        for (int j = 0; j < jmlHari; j++) { 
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
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();
        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];

        
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("Masukkan menu layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Masukkan harga per kg untuk " + layanan[i] + ": ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }
        
        int[][] dataCucian = new int[jmlLayanan][jmlHari];
        inputDataCucian(dataCucian, layanan, jmlHari);
        tampilTabel(dataCucian, layanan, harga, jmlHari);
        tampilLayananTertinggi(dataCucian, layanan);

        int hariSibuk = hariTersibuk(dataCucian, jmlHari);
        System.out.println("Hari tersibuk adalah hari ke " + (hariSibuk + 1));

        tampilPendapatan(dataCucian, layanan, harga);
        sc.close();
    }
}
