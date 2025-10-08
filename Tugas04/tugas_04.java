package Tugas04;

import java.util.Scanner;

public class tugas_04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final String pinBenar = "123456";
        int attempts = 0;
        final int maxPin = 3;
        boolean success = false;

        System.out.println(" =$$$= ATM =$$$= ");
        System.out.println("PIN: ");

        while (attempts < maxPin) {
            String input = scanner.nextLine().trim();

            if (!isValidPin(input)) {
                System.out.println("Enter PIN (6 digits).");
                System.out.println("PIN: ");
                continue;
            }

            attempts++;

            if (input.equals(pinBenar)) {
                System.out.println("Selamat Datang di ATM. Transaksi dapat dilanjutkan.");
                success = true;
                break;
            } else {
                int percobaan = maxPin - attempts;
                System.out.println("PIN salah. Sisa percobaan: " + percobaan);
                if (attempts < maxPin) {
                    System.out.println("PIN: ");
                }
            }
        }

        if (!success) {
            System.out.println("Kartu diblokir. Silakan hubungi bank.");
        }

        scanner.close();
    }

    private static boolean isValidPin(String pin) {
        if (pin.length() != 6) {
            return false;
        }
        for (char c : pin.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
}