import java.util.Scanner;

public class Day93 {
    public static void garis() {
        System.out.println("===================================");
    }

    public static void panggil(String nama) {
        garis();
        System.out.println("Nama saya " + nama);
        garis();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan nama Anda: ");
        String nama1 = in.nextLine();

        
        panggil(nama1);

        in.close();
    }
}
