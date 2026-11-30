package Jobsheet11;

import java.util.Scanner;

public class BankSampah29 {
    static double[] inputSetoran(int n) {
        Scanner sc = new Scanner(System.in);
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
            
        }
        return setoran;
    }
    static void tampilSetoran(double[] setoran) {
        System.out.println("=== DAFTAR SETORAN ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }
    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }
    static int nasabahTerbanyak(double[] setoran) {
        int setoranTerbesar = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[setoranTerbesar]) {
                setoranTerbesar = i;
            }
        }
        return setoranTerbesar;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah nasabah: ");
        int n = sc.nextInt();

        double[] dataSetoran = inputSetoran(n);
        tampilSetoran(dataSetoran);

        double totalBerat = totalSetoran(dataSetoran);
        System.out.println("Total berat setoran seluruh nasabah: " + totalBerat + " kg");

        System.out.println("=== SALDO TIAP NASABAH ===");
        double hargaPerKg = 3000;
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], hargaPerKg);
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp" + saldo);
        }
        int setoranTerbesar = nasabahTerbanyak(dataSetoran);
        System.out.println("Nasabah dengan setoran terbanyak adalah Nasabah ke-" + (setoranTerbesar + 1) + " dengan berat " + dataSetoran[setoranTerbesar] + " kg");
        sc.close();
    }
}
