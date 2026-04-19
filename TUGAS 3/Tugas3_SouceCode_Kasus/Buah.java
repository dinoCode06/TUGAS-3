import java.util.Scanner;
public class Buah {
    String nama;
    double harga;
    int stok;

    public Buah(String n, double h, int s) {
        nama = n;
        harga = h;
        stok = s;
    }

    public String getInfo() {
        return nama + " Rp " + harga + " (stok:" + stok + " kg)";
    }

    // Hitung total harga
    public double hitungTotal(int qty) {
        return harga * qty;
    }

    // Cek ketersediaan stok
    public boolean tersedia(int qty) {
        return qty <= stok;
    }

    public void kurangiStok(int qty) {
        stok -= qty;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Buah b1 = new Buah("Apel", 15000, 10);
        Buah b2 = new Buah("Jeruk", 12000, 8);
        Buah b3 = new Buah("Mangga", 20000, 5);

        Buah[] daftar = {b1, b2, b3};

        int pilih;
        double total = 0;

        do {
            for (int i = 0; i < daftar.length; i++) {
                System.out.println((i + 1) + ". " + daftar[i].getInfo());
            }

            System.out.print("\nPilih (0=stop): ");
            pilih = input.nextInt();

            if (pilih >= 1 && pilih <= 3) {
                System.out.print("Jumlah(kg): ");
                int qty = input.nextInt();

                Buah buahDipilih = daftar[pilih - 1];

                if (buahDipilih.tersedia(qty)) {
                    double harga = buahDipilih.hitungTotal(qty);
                    total += harga;
                    buahDipilih.kurangiStok(qty);
                    System.out.println("OK +Rp" + (int)harga);
                } else {
                    System.out.println("Stok tidak cukup!");
                }
            }

            System.out.println();

        } while (pilih != 0);

        System.out.println("Total: Rp" + (int)total);
    }
}