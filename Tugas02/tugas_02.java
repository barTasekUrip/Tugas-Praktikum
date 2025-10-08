

import java.util.Scanner;

public class tugas_02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int menu;

        do {
            System.out.println(" ============================ ");
            System.out.println("        Menu perhitungan      ");
            System.out.println("1. Cetak Bilangan Genap");
            System.out.println("2. Hitung Jumlah Angka");
            System.out.println("3. Keluar");
            System.out.print("Pilih Menu: ");
            menu = input.nextInt();
            
            
            switch (menu) {
                case 1:

                System.out.println("Menu 1. Cetak Bilangan");
                String ganjil = "";
                String genap = "";

                System.out.print("Print Angka: ");
                int panjangDeret = input.nextInt();
                int i = 1;
                do {
                    if (i % 2 == 1) {
                        ganjil = ganjil + i + " ";
                    } else {
                        genap = genap + i + " ";
                    } i++;
                } while (i <= panjangDeret);
                System.out.println("==============================");
                System.out.println("Deret Bilangan Genap: " + genap);
                System.out.println("Deret Bilangan Ganjil: " + ganjil);
                System.out.println("==============================");
                input.nextLine();
                break;
                case 2:
                    System.out.println("Menu 2. Hitung Jumlah Angka");
                    int deret = 1;
                    int deretSebelum = 1;
                    int jumlah = 0;
                    System.out.print("Input deret: ");
                    int inputderet = input.nextInt();
                    
                    int x = 1;
                    do {
                    System.out.println(deret + " ");
                    deret = deretSebelum + jumlah;
                    jumlah = deretSebelum;
                    deretSebelum = deret;
                    x++;
                    } while (x <= inputderet);
                    input.nextLine();
                    break;
                default: 
                    System.out.println("Pilihan tidak valid");
                    break;
                }
                
                if (menu == 3) {
                    System.out.println("Terima kasih telah menggunaakan program ini.");
                    break;
                }
            } while (menu != 3);
            


      }
 }
    
    
    

