import java.util.Scanner;
public class HitungBalok22 {

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah " + vol);
        input.close();
    }
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luas1 = hitungLuas(p, l);
        int luas2 = hitungLuas(p, t);
        int luas3 = hitungLuas(l, t);

        return 2 * (luas1 + luas2 + luas3);
    }
    
}
