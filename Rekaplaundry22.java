import java.util.Scanner;
public class Rekaplaundry22 {
    public static void inputData(String[] layanan, int[][] data) {

        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nLayanan: " + layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat cucian hari ke-" + (j + 1) + ": ");
                data[i][j] = new java.util.Scanner(System.in).nextInt();
            }

            System.out.println();
        }
    }

    public static void tampilData(String[] layanan, int[] harga, int[][] data) {
        System.out.println("\n====== Rekap Laundry ======");
        System.out.println("Layanan\t\tHaga/kg");

        for (int j = 0; j < data[0].length; j++) {
            System.out.print("\tHari " + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.print(layanan[i] + "\t\t" + harga[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.print("\t" + data[i][j]);
            }
            System.out.println();
        }
    }

    public static int totalPerlayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    public static void layananTerbanyak(int[][] data, String[] layanan) {
        int indeks = 0;
        int terbesar = totalPerlayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int total = totalPerlayanan(data, i);

            if (total > terbesar) {
                terbesar = total;
                indeks = i;
            }
        }

        System.out.println("\nLayanan dengan total cucian tertinggi: " + layanan[indeks]);
        System.out.println("Total berat cucian: " + terbesar + " kg");
    }

    public static int hariTersibuk(int[][] data) {
        int indeks = 0;
        int terbesar = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (totalHari > terbesar) {
                terbesar = totalHari;
                indeks = j;
            }
        }

        return indeks;
    }

    public static void hitungPendapatan(String[] layanan, int[] harga, int[][] data) {
        int totalPendapatan = 0;

        System.out.println("\n======= Pendapatan Laundry =======");

        for (int i = 0; i < layanan.length; i++) {
            int totalBerat = totalPerlayanan(data, i);
            int pendapatan = totalBerat * harga[i];

            System.out.println(layanan[i] + ": Rp" + pendapatan);

            totalPendapatan += pendapatan;
        }
        System.out.println("Total seluruh Pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {

        String[] layanan ={"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Ekspress"};
        int[] harga = {6000, 8000, 5000, 12000};
        int[][] data = {{12, 15, 10, 18, 20, 25}, {20, 18, 22, 15, 30, 35}, {8, 5, 10, 7, 6, 12}, {3, 6, 2, 5, 8, 10}};

        tampilData(layanan, harga, data);

        System.out.println("\n======= TOTAL BERAT PERLAYANAN =======");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerlayanan(data, i) + " kg");
        }

        layananTerbanyak(data, layanan);
        int hariTersibuk = hariTersibuk(data);
        hitungPendapatan(layanan, harga, data);

    }
}
