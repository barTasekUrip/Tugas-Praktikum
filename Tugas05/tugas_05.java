package Tugas05;

public class tugas_05 {
    public static void main(String[] args) {
        String[] karyawan = {"Andi", "Budi", "Citra", "Dina", "Eka"};
        int jumlah = karyawan.length;

        System.out.println("Jadwal Shift Pasangan Unik:");
        int hari = 1;
        for (int i = 0; i < jumlah - 1; i++) {
            for (int j = i + 1; j < jumlah; j++) {
                System.out.println("Hari " + hari + ": " + karyawan[i] + " & " + karyawan[j]);
                hari++;
            }
        }
    }
}