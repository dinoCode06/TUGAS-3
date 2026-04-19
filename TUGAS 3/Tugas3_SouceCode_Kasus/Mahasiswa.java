import java.util.Scanner;

public class Mahasiswa{
    String nama,nim;
    int jumlahMk;
    int nilai[];

    Mahasiswa(String nm,String ni,int jmk){
        nama = nm;
        nim = ni;
        jumlahMk = jmk;
        nilai = new int[jumlahMk];
    }

    void inputNilai(Scanner sc){
       for(int i = 0; i < jumlahMk; i++){
            System.out.print("Nilai Mk-" + (i+1)+": ");
            nilai[i] = sc.nextInt();
       }

    }

    double hitungRataRata(){
        double total = 0;
        for(int i = 0; i < jumlahMk; i++){
            total += nilai[i];
        }

        return total / jumlahMk;
    }

    char tentukanGrade(){
    double rata = hitungRataRata();

    if(rata >= 90){
        return 'A';
    } else if(rata >= 80){
        return 'B';
    } else if(rata >= 70){
        return 'C';
    } else if(rata >= 60 ){
        return 'D';
    } else {
        return 'E';
    }
    }

    boolean lulus(){  
        if(tentukanGrade() == 'E'){
            return false;
        }else{
            return true;
        }
    }

   public static void main(String[] args){
    Scanner masuk = new Scanner(System.in);

    System.out.print("Nama : ");
    String nm = masuk.nextLine();

    System.out.print("Nim : ");
    String ni = masuk.nextLine();

    System.out.print("Jml MK : ");
    int jmk = masuk.nextInt();

    Mahasiswa mhs = new Mahasiswa(nm, ni, jmk);

    mhs.inputNilai(masuk);
    
    System.out.println("===RAPOR===");
    System.out.println("Nama  : " + nm);
    System.out.println("Nim   : " + ni);
    System.out.println("Nilai");
    for(int i = 0; i <jmk; i++){
        System.out.println("Mk-"+ (i+1) +": "+ mhs.nilai[i]);
    }
    System.out.println( "Rata : " + mhs.hitungRataRata());
    System.out.println( "Grade : " + mhs.tentukanGrade());
    System.out.println( "lulus : " + mhs.lulus());

   } 
}
