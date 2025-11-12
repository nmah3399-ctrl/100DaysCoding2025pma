import java.util.Scanner;

public class Day66 {

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("masukkan angka: ");
        int angka = n.nextInt();
        
        for(int i =1; i<=angka; i++){
            System.out.println("|>,<"); 
        }
        
    }
    
}
