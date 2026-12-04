
import java.util.Scanner;

public class Day94 {
    public static void garis (int panjang, char simbol){
        for ( int i =0; i < panjang; i++){
            System.out.print(simbol);
        }
        System.out.println();
    }

    public static void info (String nama, int  umur, double nilai){
        System.out.println("Nama : "+nama);
        System.out.println("Umur : "+umur);
        System.out.println("Nilai : "+nilai);
    }


    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
       

        System.out.print("masukkan nama : ");
        String nama = in.nextLine();

        System.out.print("Masukkan umur : ");
        int umur = in.nextInt();

        System.out.print("Masukkan Nilai : ");
        double nilai = in.nextDouble();

        garis(40,'=');

        info(nama, umur, nilai);
        garis(40, '-');
    }
}
