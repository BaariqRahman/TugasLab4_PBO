
package mntukanblngan;

import java.util.Scanner;

public class Mntukanblngan {

    
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        
        System.out.print("Masukan Bilangan : ");
        int bilangan = Sc.nextInt();
        
        if(bilangan % 2 == 0){
            System.out.println("bilangan genap adalah : " + bilangan);
        }else{
            System.out.println("bilangan ganjil adalah : " + bilangan);
        }
    }
} 
    
   
    

