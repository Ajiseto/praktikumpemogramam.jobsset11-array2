import java.util.Scanner;

public class tugas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int JUMLAH_RESPONDEN = 10;
        int JUMLAH_PERTANYAAN = 6;
        int[][] survei = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];
        double totalKeseluruhan = 0;

        System.out.println("=== PROGRAM HASIL SURVEI ===");

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            System.out.println("\nResponden ke-" + (i + 1));

            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                do {
                    System.out.print("Pertanyaan " + (j + 1) + " (1-5): ");
                    survei[i][j] = sc.nextInt();

                if (survei[i][j] < 1 || survei[i][j] > 5) {
                        System.out.println("Nilai harus antara 1 sampai 5!");
                    }

                } while (survei[i][j] < 1 || survei[i][j] > 5);
            }
        }

        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            double totalPerResponden = 0;

            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                totalPerResponden += survei[i][j];
            }

            double rataRata = totalPerResponden / JUMLAH_PERTANYAAN;

            System.out.println("Responden ke-" + (i + 1) + ": " + rataRata);
            totalKeseluruhan += totalPerResponden;
        }
        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");

        for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
            double totalPerPertanyaan = 0;

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
                totalPerPertanyaan += survei[i][j];
        }
            double rataRata = totalPerPertanyaan / JUMLAH_RESPONDEN;

            System.out.println("Pertanyaan ke-" + (j + 1) +
                    ": " + rataRata);
        }
        double rataRataKeseluruhan = totalKeseluruhan / (JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN);
        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.println("Rata-rata survei: " + rataRataKeseluruhan);
        sc.close();
    }
}