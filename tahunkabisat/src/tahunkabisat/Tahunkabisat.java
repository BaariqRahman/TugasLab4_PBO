
package tahunkabisat;

import java.util.Scanner;

public class Tahunkabisat {

  
    public static void main(String[] args) {
        Scanner Sc =  new Scanner(System.in);
        
        int tahun;
        
        System.out.println("Penentu tahun kabisat");
        
        System.out.print("Masukan Tahun : ");
        tahun = Sc.nextInt();
        
        if ((tahun % 4 == 0 && tahun % 100 !=0) || tahun % 400 == 0){ 
            System.out.println(" tahun kabisat adalah: " + tahun);
        }else{
            System.out.println("Bukan tahun kabisat : " + tahun);
        }
            
        
        
       
    }
    
}
