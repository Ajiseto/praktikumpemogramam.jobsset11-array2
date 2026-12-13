import java.util.Scanner;

public class BIoskopwithscanner {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[][] penonton = new String[4][2];

        int pilihan;

        do {

            System.out.println("\n=== MENU BIOSKOP ===");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");

            pilihan = sc.nextInt();
            sc.nextLine();

            if (pilihan == 1) {

                System.out.print("Masukkan nama: ");
                String nama = sc.nextLine();

                System.out.print("Masukkan baris: ");
                int baris = sc.nextInt();

                System.out.print("Masukkan kolom: ");
                int kolom = sc.nextInt();
                sc.nextLine();

                if (baris >= 1 && baris <= 4 &&
                    kolom >= 1 && kolom <= 2) {

                    penonton[baris - 1][kolom - 1] = nama;

                } else {
                    System.out.println("Nomor kursi tidak tersedia.");
                }

            } else if (pilihan == 2) {

                for (int i = 0; i < penonton.length; i++) {

                    for (int j = 0; j < penonton[i].length; j++) {

                        if (penonton[i][j] == null) {
                            System.out.print("***\t");
                        } else {
                            System.out.print(penonton[i][j] + "\t");
                        }

                    }

                    System.out.println();
                }

            } else if (pilihan == 3) {

                System.out.println("Program selesai.");

            } else {

                System.out.println("Pilihan tidak tersedia.");

            }

        } while (pilihan != 3);

        sc.close();
    }
}
