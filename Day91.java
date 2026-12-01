public class Day91 {
    
    public class DemoKeywordReturn {

    
    public static String tentukanGrade(int nilai) {
        if (nilai < 0 || nilai > 100) {
            return "Nilai Tidak Valid"; // Langsung keluar jika di luar 0-100
        }
        if (nilai >= 85) {
            return "A";
        }
        if (nilai >= 75) {
            return "B";
        }
        if (nilai >= 60) {
            return "C";
        }
        return "E"; 
    }


    
    public static void main(String[] args) {
        System.out.println("Grade 90  : " + tentukanGrade(90));
        System.out.println("Grade 120 : " + tentukanGrade(120));

        
    }
}
}
