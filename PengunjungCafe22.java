public class PengunjungCafe22 {

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
    public static void main(String[] args) {
        daftarPengunjung(5, "Ali", "Budi", "Citra");

        System.out.println("Total 1 berang: Rp" + hitungTotalBelanja(10000));
        System.out.println("Total 3 barang: Rp" + hitungTotalBelanja(10000, 15000, 20000));
        System.out.println("Total 5 barang: Rp" + hitungTotalBelanja(5000, 10000, 15000, 20000, 25000));
    }
    public static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int i = 0; i < harga.length; i++ ) {
            total += harga[i];
        }

        return total;
    }
}
