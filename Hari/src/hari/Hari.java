
package hari;
import java.util.Scanner;

public class Hari {

    
    public static void main(String[] args) {
        
        Scanner Sc = new Scanner(System.in);
        
        
        System.out.println("1. Senin");
        System.out.println("2. Selasa");
        System.out.println("3. Rabu");
        System.out.println("4. Kamis");
        System.out.println("5. Jum'at");
        System.out.println("6. Sabtu");
        System.out.println("7. Minggu");
        
        System.out.print("Pilih Hari : ");
        int pilihan = Sc.nextInt();
        
        switch (pilihan){
            case 1:{
                 System.out.println("Sekarang adalah hari senin ");        
                 break;
            }case 2:{
                 System.out.println("Sekarang adalah hari Selasa ");        
                 break;
            }case 3:{
                 System.out.println("Sekarang adalah hari Rabu ");        
                 break; 
            }case 4:{
                 System.out.println("Sekarang adalah hari kamis ");        
                 break;
            }case 5:{
                System.out.println("Sekerang adalah hari Jum'at ");
                break;
            }case 6:{
                System.out.println("Sekarang adalah  hari sabtu");
                break;
            }case 7: {
                System.out.println("Sekarang adalah minggu");
                break;
            }
                
                
   }
 }
}