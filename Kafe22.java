import java.util.Scanner;
public class Kafe22 {

    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        if (isMember) {
            System.out.println("anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <=16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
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

            System.out.print("Masukkan nama pelanggan : ");
            String nama = sc.nextLine();
            System.out.print("Status member (y/n)     : ");
            String status = sc.nextLine();
            System.out.print("Masukkan jam kunjung    : ");
            int jam = sc.nextInt();

            boolean member = false;
            if (status.equalsIgnoreCase("y")) {
                member = true;
            }

            Menu(nama, member, jam);

            sc.close();
    }
}