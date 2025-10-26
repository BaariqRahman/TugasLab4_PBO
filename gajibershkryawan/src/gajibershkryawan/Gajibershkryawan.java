package gajibershkryawan;

import  java.util.Scanner;

public class Gajibershkryawan {

  
    public static void main(String[] args) {
        
        Scanner Sc = new Scanner(System.in);
        
        System.out.print("Masukan NIK : ");
        double nik  = Sc.nextDouble();
        
        System.out.print("Masukan Nama karyawan : ");
        String nama = Sc.next();
        
        System.out.print("Masukan kode golongan(1-4) : ");
        int gol = Sc.nextInt();
        
        System.out.print("Masukan jumlah anak : ");
        double anak = Sc.nextDouble();
        
        double gapok = 0;
        double  tunjangan_psngan = 0;
        double tunjangan_ank = 0;
        
        switch(gol){
            case 1:
                gapok = 1200000;
                break;
            case 2:
                gapok = 1500000;
                break;
            case 3:
                gapok =1750000;
                break;
            case 4:
                gapok =  2000000;
                tunjangan_psngan = 0.10 * gapok;
                tunjangan_ank = 0.05 * gapok * anak;  
                break;
              default:
                  System.out.println("kode golongan tidak ada");
        }
                double total_tunjangan = tunjangan_psngan + tunjangan_ank;
                double gaji_bersih =  gapok + total_tunjangan;
                
                System.out.println("-------Rincian Gaji------");
                
                System.out.println("NIK : " + nik);
                System.out.println("Nama Karyawan : " + nama);
                System.out.println("Kode Golongan : " + gol);
                System.out.println("Gaji Pokok : " + gapok);
                System.out.println("Tunjangan Pasangan : " + tunjangan_psngan);
                System.out.println("Tunjangan  Anak : " + tunjangan_ank);
                System.out.println("Total Tunjangan : " + total_tunjangan);
                System.out.println("Gaji Bersih : " + gaji_bersih);
        
    }
    
}
