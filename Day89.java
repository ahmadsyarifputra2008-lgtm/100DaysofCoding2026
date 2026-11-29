package src;

public class Day89 {
  public class DemoMethodNonVoid {

    //non-void 1
    public static int hitungTotalBelanja() {
        int hargaBaju = 120000;
        int hargaCelana = 180000;
        int total = hargaBaju + hargaCelana;
        
        return total;
    }
    
    //non-void 2
    public static double ambilDiskonMember() {
        return 0.15; 
    }

    public static void main(String[] args) {
       
        int total = hitungTotalBelanja();
        double diskon = ambilDiskonMember();
        double totalBayar = total - (total * diskon);

        System.out.println("Total Belanja : Rp " + total);
        System.out.println("Total Bayar   : Rp " + totalBayar);

      
    }
}

}
