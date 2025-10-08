
    package Tugas03;

import java.util.Scanner;

public class tugas_03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int fullPasien = 10;
        int[] antrean = new int[fullPasien];
        int jumlahAntrian = 0;
        
        System.out.println("Input jumlah pasien yang datang: ");
        int jumlahPasien = input.nextInt();

        for (int i = 0; i < jumlahPasien; i++) {
            if (jumlahAntrian == fullPasien) {
                System.out.println("Antrean Penuh!. Melayani pasien nomor " + antrean[0] + " terlebih dahulu");
                for (int j = 0; j < jumlahAntrian; j++) {
                    antrean[j] = antrean[j + 1];
                }

                antrean[jumlahAntrian - 1] = i;
                jumlahAntrian++;
                System.out.println("Pasien nomor " + i + " masuk antrean");
                System.out.println("Jumlah antrean saat ini: " + jumlahAntrian);
            }
            System.out.println(" === Pasien yang masih dalam antrean ===");
            for (int k = 0; k < jumlahAntrian; k++) {
                System.out.print(antrean[k] + " ");
            }
        }

    }    
}

