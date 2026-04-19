//Nama : Aldino Jonathan
//Nim  : 13020240089
//Kelas: A3

import java.util.Scanner;

public class kalkulator {

    double angka1, angka2;
    char operator;

    // Constructor
    kalkulator(double a1, double a2, char op) {
        angka1 = a1;
        angka2 = a2;
        operator = op;
    }

    double tambah() {
        return angka1 + angka2;
    }

    double kurang() {
        return angka1 - angka2;
    }

    double kali() {
        return angka1 * angka2;
    }

    double bagi() {
        if (angka2 == 0) {
            System.out.println("Error: pembagian nol");
            return 0;
        }
        return angka1 / angka2;
    }

    void tampilHasil() {
        switch (operator) {
            case '+':
                System.out.println("hasil :" + angka1 +" + "+ angka2 +" = "+ tambah());
                break;
            case '-':
                System.out.println("hasil :" + angka1 +" - "+ angka2 +" = "+ kurang());
                break;
            case '*':
                System.out.println("hasil :" + angka1 +" * "+ angka2 +" = "+ kali());
                break;
            case '/':
                System.out.println("hasil :" + angka1 +" / "+ angka2 +" = "+bagi());
                break;
            default:
                System.out.println("Operator tidak valid");
        }
    }

    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        char lagi;

        do {
            System.out.print("Angka 1: ");
            double a1 = masuk.nextDouble();

            System.out.print("Angka 2: ");
            double a2 = masuk.nextDouble();

            System.out.print("Operator: ");
            char op = masuk.next().charAt(0);

            kalkulator k = new kalkulator(a1, a2, op);
            k.tampilHasil();

            System.out.print("Ulang lagi? (y/n): ");
            lagi = masuk.next().charAt(0);

        } while (lagi == 'y');

        System.out.println("Program selesai");
    }
}