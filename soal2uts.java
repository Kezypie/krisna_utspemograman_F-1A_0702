import java.util.Scanner;

public class soal2uts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;
        double gajiperbulan  , gajibersih, potongankesehatansetahun, gajipertahun, biayakesehatan;

    do {
        System.out.println();
        System.out.println("Pilih menu ya tuan");
        System.out.println("1.HitungGajiPerbulan");
        System.out.println("2.HitungGajiPertahun");
         System.out.println("3. Keluar Program");
        System.out.print("\nPilihan Menu");
        pilihan = sc.nextInt();
        System.out.print("gajiperbulan: ");
        gajiperbulan = sc.nextDouble();

        if (pilihan >= 3) {
                System.out.println("\nPilihan tidak valid");
            }

            switch (pilihan) {
                case 1:

                    System.out.print("Gaji Perbulan: ");
                    gajiperbulan = sc.nextDouble();
                    System.out.print("Gaji Bersih: ");
                    gajibersih = sc.nextDouble();
                    System.out.print("Biaya Kesehatan: ");
                    biayakesehatan= sc.nextDouble();
                    
                    gajibersih = gajiperbulan;
                    gajiperbulan =  gajibersih - 0.10;
                    if (gajiperbulan >  10000000) {
                        System.out.println( "\nGaji Perbulan: " + gajiperbulan);
                        System.out.println("pendapatan tinggi");
                    } else {
                        System.out.println("pendapatan rendah");
                        
                    }
                    break;

            
                case 2:
                    gajipertahun = gajiperbulan * 12;

                    if (gajipertahun == 0); 
                        System.out.println("Data belum tersedia");
                    if (gajipertahun >  10000000) {
                        System.out.println( "\nGaji Pertahun: " + gajipertahun);
                        System.out.println("pendapatan tinggi");
                    } else {
                        System.out.println("pendapatan rendah");
                        
                    }
                
                 break;
                    
                case 3:

                    break;

                default:
                    break;
          
              }
         } while (pilihan != 3);    

    } 
 }
