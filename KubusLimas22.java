import java.util.Scanner;
public class KubusLimas22 {
    static int luasPersegi (int s) {
        int luas = s * s;
        return luas;
    }

    static int VolumeKubus (int s) {
        int volume = luasPersegi(s) * s;
        return volume;
    }

    static int luasPermukaanKubus (int s) {
        int luas = 6 * luasPersegi(s);
        return luas;
    }

    static double volumeLimasPersegi (int s, int t) {
        double volume = (luasPersegi(s) * t) / 3.0;
        return volume;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;
        do {
            System.out.println("1. Volume kubus");
            System.out.println("2. Luas permukaan kubus");
            System.out.println("3. Volume limas persegi");
            System.out.println("0. Keluar");
            System.out.print("Masukkan pilihan menu: ");
            pilihan = input.nextInt();

            if (pilihan == 1) {
                System.out.print("Masukkan sisi kubus: ");
                int s = input.nextInt();
                System.out.println("Volume kubus adalah: " + VolumeKubus(s));
            } else if (pilihan == 2) {
                System.out.print("Masukkan sisi kubus: ");
                int s = input.nextInt();
                System.out.println("Luas permukaan kubus adalah: " + luasPermukaanKubus(s));
            } else if (pilihan == 3) {
                System.out.print("Masukkan sisi alas limas: ");
                int s = input.nextInt();
                System.out.print("Masukkan tinggi limas: ");
                int t = input.nextInt();
                System.out.println("Volume limas persegi adalah: " + volumeLimasPersegi(s, t));
            } else if (pilihan == 0) {
                System.out.println("Keluar.");
            } else {
                System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }while (pilihan != 0);
        input.close();
    }
}