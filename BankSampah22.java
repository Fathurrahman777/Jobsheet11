import java.util.Scanner;
public class BankSampah22 {
    Scanner input = new Scanner(System.in);

    public static double[] inputSetoran (int n) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            Scanner input = new Scanner(System.in);
            System.out.print("Masukkan jumlah setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }

    public static void  tampilSetoran (double[] setoran) {
        System.out.println("\nDaftar Setoran Nasabah:");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    public static double totalSetoran (double[] setoran) {
        double totalBerat = 0;
        for (int i = 0; i < setoran.length; i++) {
            totalBerat += setoran[i];
        }
        return totalBerat;
    }

    public static double hitungSaldo (double totalBerat, double hargaPerKg) {
        double saldo = totalBerat * hargaPerKg;
        return saldo;
    }

    public static int nasabahTerbanyak(double[] setoran) {
        int indeks = 0;
         for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeks]) {
                indeks = i;
            }
         }
         return indeks;
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah nasabah: ");
        int n = input.nextInt();

        double[] setoran = inputSetoran(n);
        tampilSetoran(setoran);
        double totalBerat = totalSetoran(setoran);
        System.out.println("Total berat setoran seluruh nasabah: " + totalBerat + " kg");
        System.out.println("\nSaldo Nasabah:");

        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);

            System.out.println("Saldo Nasabah ke-" + (i + 1) + ": Rp" + saldo);
        }
        int indeks = nasabahTerbanyak(setoran);

        System.out.println("Nasabah dengan setoran terbanyak adalah nasabah ke-" + (indeks + 1));
    }
}