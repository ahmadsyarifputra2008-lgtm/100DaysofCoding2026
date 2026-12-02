public class Day92 {
    
    public static void main(String[] args) {
        double angka1 = 7.2;
        double angka2 = 7.5;
        double angka3 = 7.8;

       
        System.out.println("=== Math.ceil() ===");
        System.out.println("ceil(7.2) : " + Math.ceil(angka1)); // 8.0
        System.out.println("ceil(7.8) : " + Math.ceil(angka3)); // 8.0

        
        System.out.println("\n=== Math.floor() ===");
        System.out.println("floor(7.2): " + Math.floor(angka1)); // 7.0
        System.out.println("floor(7.8): " + Math.floor(angka3)); // 7.0

        
        System.out.println("\n=== Math.round() ===");
        System.out.println("round(7.2): " + Math.round(angka1)); // 7
        System.out.println("round(7.5): " + Math.round(angka2)); // 8
        System.out.println("round(7.8): " + Math.round(angka3)); // 8
    }

}
