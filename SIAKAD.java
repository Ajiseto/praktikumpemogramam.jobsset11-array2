import java.util.Scanner;
public class SIAKAD {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah mahasiswa: ");
        int jumlahMahasiswa = sc.nextInt();

        System.out.print("Jumlah mata kuliah: ");
        int jumlahMataKuliah = sc.nextInt();

        int[][] nilai = new int[jumlahMahasiswa][jumlahMataKuliah];

        for (int i = 0; i < nilai.length; i++) {

            double totalPerSiswa = 0;

            System.out.println("Mahasiswa ke-" + (i + 1));

            for (int j = 0; j < nilai[i].length; j++) {

                System.out.print("Nilai mata kuliah "
                        + (j + 1) + ": ");

                nilai[i][j] = sc.nextInt();

                totalPerSiswa += nilai[i][j];

            }

            System.out.println("Rata-rata mahasiswa: "
                    + totalPerSiswa / nilai[i].length);
        }

        for (int j = 0; j < nilai[0].length; j++) {

            double totalPerMatkul = 0;

            for (int i = 0; i < nilai.length; i++) {

                totalPerMatkul += nilai[i][j];

            }

            System.out.println("Rata-rata mata kuliah ke-"
                    + (j + 1) + ": "
                    + totalPerMatkul / nilai.length);
        }

        sc.close();
    }
}