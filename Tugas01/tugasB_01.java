import java.util.Scanner;

public class tugasB_01 {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        int deret = 1;
        int deretSebelum = 1;
        int penjumlah = 0;
        System.out.print("Deret: ");
        int jumlahDeret = input.nextInt();

        int i = 1;
        do {
            System.out.print(deret + " ");
            deret = deretSebelum + penjumlah;
            penjumlah = deretSebelum;
            deretSebelum = deret;
            i++;
        } while (i <= jumlahDeret);

        }
    }
    
