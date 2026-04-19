import java.util.Scanner;

class KonversiWaktu {
    long totalDetik;
    long detikSekarang;
    long totalMenit;
    long menitSekarang;
    long totalJam;
    long jamSekarang;

    KonversiWaktu(long td) {
        totalDetik = td;
    }

    long hitungDetikSekarang() {
        detikSekarang = totalDetik % 60;
        return detikSekarang;
    }

    long hitungTotalMenit() {
        totalMenit = totalDetik / 60;
        return totalMenit;
    }

    long hitungMenitSekarang() {
        menitSekarang = totalMenit % 60;
        return menitSekarang;
    }

    long hitungTotalJam() {
        totalJam = totalMenit / 60;
        return totalJam;
    }

    long hitungJamSekarang() {
        jamSekarang = totalJam % 24;
        return jamSekarang;
    }

    void konversi() {
        hitungDetikSekarang();
        hitungTotalMenit();
        hitungMenitSekarang();
        hitungTotalJam();
        hitungJamSekarang();
    }

    void tampilkanWaktu() {
        System.out.println("\n=====================");
        System.out.println("Waktu: " + jamSekarang + ":" + menitSekarang + ":" + detikSekarang);
        System.out.println("=====================");

        System.out.println("\nTotal Detik  : " + totalDetik);
        System.out.println("Detik        : " + detikSekarang);
        System.out.println("Menit        : " + menitSekarang);
        System.out.println("Jam          : " + jamSekarang);
    }
}

public class KonvesiWaktu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan total detik: ");
        long totalDetik = input.nextLong();

        KonversiWaktu kw = new KonversiWaktu(totalDetik);
        kw.konversi();
        kw.tampilkanWaktu();
    }
}