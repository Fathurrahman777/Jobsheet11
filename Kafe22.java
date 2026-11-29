import java.util.Scanner;
public class Kafe22 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Capucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silanhkan pilih menu yang anda inginkan");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true);

        String status = "y";
        int totalBayar = 0;

        while (status.equalsIgnoreCase("y")) {
        System.out.print("\nMasukkan nomor menu yang di ingin anda pesan : ");
        int pilihanMenu = sc.nextInt();

            if (pilihanMenu >= 1 && pilihanMenu <= 6 ) {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                int banyakItem = sc.nextInt();
                
                totalBayar += hitungTotalHarga22(pilihanMenu, banyakItem);
            } else {
                System.out.println("Menu tidak tersedia");
            }
        System.out.print("Ingin memesan menu lagi? (Y/N): ");
        status = sc.next();
        }

        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.next();

        int besarDiskon = hitungDiskon(totalBayar, kodePromo, true);
        int totalAkhir = totalBayar - besarDiskon;

        System.out.println("Total harga untuk pesanan anda: Rp" + totalBayar);
        System.out.println("besar diskon untuk pesanan anda: Rp" + besarDiskon);
        System.out.println("Total yang harus dibayar: Rp" + totalAkhir);
    }
    public static int hitungTotalHarga22 (int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static int hitungDiskon (int total, String kodePromo, boolean isMember) {
        int diskonPromo = 0;

        if (kodePromo.equals("DISKON50")) {
            diskonPromo = (total * 50) / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskonPromo = (total * 30) / 100;
        } else {
            System.out.println("Kode promo invalid");
        }

        int diskonMember = 0;
        if (isMember) {
            diskonMember = (total * 10) / 100;
        }
        int  totalDiskon = diskonPromo + diskonMember;
        if (totalDiskon > total) {
            totalDiskon = total;
        }
        return totalDiskon;
    }
}