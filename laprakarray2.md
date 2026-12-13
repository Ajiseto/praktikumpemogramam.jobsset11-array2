JOBSHEET 9 - CASE STUDY: Array 2 WITH GIT AND GITHUB

Student Identity
Name: Adjie seto hidayatullah
Student ID (NIM): 264107020225
Class / No. Attendance : TI-1I / 01

Programming Fundamentals Course
Session                 12 (Week 10)
Lab Duration        :   225 minutes – Experiment 1 (50'), Experiment 2 (70'), Experiment 3 (30'), 
                        Experiment 4 (75'). Independent assignment: 75'.
Supporting materials:   Slides "Array 2" (Indonesian version) and "Array 2 EN" (English version).
Preparation         :   JDK and a text editor or IDE. Understanding of one-dimensional arrays and 'for' loops.

After completing this worksheet, students will be able to:
• Declare, instantiate, and initialize 2D arrays in Java.
• Access and populate elements of a 2D array using row and column indices.
• Process 2D arrays using nested loops (both `for` and `for-each` loops).
• Create 2D arrays with varying row lengths (*jagged arrays*).
• Calculate the average value for each row and each column within the context of real-world case studies.

Case Study Exercises: New Concepts
1 Mini Cinema:                          Declaration, initialization, and access; row and column indices, `length`, `foreach`
2 Cinema with Scanner:                  Interactive input and menus; nested input, index validation, `null`
3 Numbers:                              2D array with varying row lengths; `new int[3][]`, length of each row
4 SIAKAD (Academic Information System): Student grade case study; calculating averages per row and per column

Experiment 1: Declaring, Initializing, and Displaying a 2D Array

```java
public class BIoskop001 {

    public static void main(String[] args) {
        String [][] penonton = new String [4][2];

        penonton[0][0] = "Amin";
        penonton[0][1] = "Budi";
        penonton[1][0] = "Citra";
        penonton[1][1] = "Dewi";
        penonton[2][0] = "Eko";
        penonton[2][1] = "Fajar";
        penonton[3][0] = "Gita";
        penonton[3][1] = "Hadi";
        
        System.out.printf("%s \t %s\n", penonton[0][0], penonton[0][1]);
        System.out.printf("%s \t %s\n", penonton[1][0], penonton[1][1]);
        System.out.printf("%s \t %s\n", penonton[2][0], penonton[2][1]);
        System.out.printf("%s \t %s\n", penonton[3][0], penonton[3][1]);


        System.out.println(penonton.length);
        System.out.println(penonton[0].length);
        System.out.println(penonton[1].length);
        System.out.println(penonton[2].length);
        System.out.println(penonton[3].length);

        System.out.println(penonton.length);
        for(int i = 0; i < penonton.length; i++){
            System.out.println("panjang baris ke-" + i + " = " + penonton[i].length);
        }

        System.out.println(penonton.length);
        for (String[] barispenonton : penonton){
            System.err.println("panjang baris: " + barispenonton.length);
        }

        System.out.println("Penonton pada baris ke-3: ");
        for (int i = 0; i < penonton[2].length; i++) {
             System.out.println(penonton[2][i]);
        }

        System.out.println("Penonton pada baris ke-3: ");
        for (String i : penonton[2]) {
            System.out.println(i);
        }

        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Penonton pada baris ke-" + (i + 1) + ": " + String.join(", ", penonton[i]));
        }
    }
}
```
```java
program results
Amin     Budi
Citra    Dewi
Eko      Fajar
Gita     Hadi
4
2
2
2
2
4
panjang baris ke-0 = 2
panjang baris ke-1 = 2
panjang baris ke-2 = 2
panjang baris ke-3 = 2
4
panjang baris: 2
panjang baris: 2
panjang baris: 2
panjang baris: 2
Penonton pada baris ke-3: 
Eko
Fajar
Penonton pada baris ke-3: 
Eko
Fajar
Penonton pada baris ke-1: Amin, Budi
Penonton pada baris ke-2: Citra, Dewi
Penonton pada baris ke-3: Eko, Fajar
Penonton pada baris ke-4: Gita, Hadi
```
Experiment 1 Questions
1. Must the elements of an array be filled sequentially, starting from index 0? 
Explain!No. Array elements can be populated in any order, provided that the row and column indices used remain within the bounds of the array.
```java
penonton[2][1] = "Farhan";
penonton[0][0] = "Amin";
penonton[1][0] = "Candra";
```

2. Why does `null` appear in the list of audience names? Explain in the context of default array values.
This is because array elements of type String have a default value of `null` if no value has been assigned to them.
In the example provided in the worksheet, the seat in the fourth row, second column has not been assigned a value, which is why it displays `null`.

3. Complete the assignments from step 3 for any unfilled elements, then run the program again.
```java
penonton[3][1] = "Hana";
```
4. Add the following code after step 4. Explain the function of `penonton.length` and `penonton[0].length`!
1 System.out.println(penonton.length);
2 System.out.println(penonton[0].length);
3 System.out.println(penonton[1].length);
4 System.out.println(penonton[2].length);
5 System.out.println(penonton[3].length);
Code 6: Array length and the length of each row
 
 `penonton.length` is used to determine the number of rows in the array.
 `penonton[0].length` is used to determine the number of columns in the first row.
4
2
2
2
2

5. Do `penonton[0].length`, `penonton[1].length`, `penonton[2].length`, and `penonton[3].length` have the same value? Why?
Yes. All rows have a length of 2 because the array is created using:
```java
String[][] penonton = new String[4][2];
```
This means there are 4 rows, and each row has 2 columns.

6. Modify the code from question 4 to display the length of each row using a `for` loop. Compile, run, and observe the results.
1 System.out.println(penonton.length);
2
3 for (int i = 0; i < penonton.length; i++) {
4 System.out.println("Length of row " + (i + 1) + ": " + 
penonton[i].length);
5 }
Code 7: Length of each row using a `for` loop
```java
System.out.println(penonton.length);

for (int i = 0; i < penonton.length; i++) {

    System.out.println("Panjang baris ke-" + (i + 1)
            + ": " + penonton[i].length);

}
```
4
Panjang baris ke-1: 2
Panjang baris ke-2: 2
Panjang baris ke-3: 2
Panjang baris ke-4: 2

7. Modify the code from question 5 to display the length of each row using a `foreach` loop. Compile, run, and observe the results.
1 System.out.println(penonton.length);
2
3 for (String[] barisPenonton : penonton) {
4 System.out.println("Length of row: " + barisPenonton.length); 5 }
Code 8: length of each row using a foreach loop
```java
System.out.println(penonton.length);

for (String[] barisPenonton : penonton) {

    System.out.println("Panjang baris: "
            + barisPenonton.length);

}
```
4
Panjang baris: 2
Panjang baris: 2
Panjang baris: 2
Panjang baris: 2

8. Add code to display the names of the audience members in the 3rd row (index 2) 
using a for loop. Compile, run, and observe the results.
1 System.out.println("Audience members in the 3rd row: ");
2
3 for (int i = 0; i < penonton[2].length; i++) {
4 System.out.println(penonton[2][i]);
5 }
Code 9: audience members in the 3rd row using a for loop
```java
System.out.println("Penonton pada baris ke-3:");

for (int i = 0; i < penonton[2].length; i++) {

    System.out.println(penonton[2][i]);

}
```
Eka
Farhan

9. Modify the code from question 8 to use a foreach loop instead. Compile, 
run, and observe the results.

2
3 for (String i : penonton[2]) {
4 System.out.println(i);
5 }
Code 10: Spectators in the 3rd row using a foreach loop
```java
System.out.println("Penonton pada baris ke-3:");

for (String nama : penonton[2]) {

    System.out.println(nama);

}
```
Eka
Farhan

10. Modify the code from question 9 to display the names of the spectators in each row. 
Use String.join(), compile, run, and observe the results.
1 for (int i = 0; i < penonton.length; i++) {
2 System.out.println("Spectators in row " + (i + 1) + ": " + 
String.join(", ", penonton[i]));
3 }
Code 11: Spectators in each row using String.join()
```java
for (int i = 0; i < penonton.length; i++) {

    System.out.println("Penonton pada baris ke-" + (i + 1)
            + ": " + String.join(", ", penonton[i]));

}
```
Penonton pada baris ke-1: Amin, Bena
Penonton pada baris ke-2: Candra, Dela
Penonton pada baris ke-3: Eka, Farhan
Penonton pada baris ke-4: Gisel, Hana

11. In your opinion, what are the advantages and disadvantages of a foreach loop compared to a standard for loop?
Advantages of foreach:
 Simpler code syntax.
 Easier to use for reading all elements.
 No need to manually manage indices.
Disadvantages of foreach:
 Cannot access the index directly.
 Less flexible for modifying array elements based on their index.
 Not suitable for processes that require knowledge of an element's specific position.

12. What is the maximum row index for the `penonton` (spectators) array? How is this value determined?
The maximum row index is 3, because there are 4 rows.
Indices start at 0, so the row indices are 0, 1, 2, and 3.

13. What is the maximum column index for the `penonton` array? Is this value the same for every row?
The maximum column index is 1, as each row has 2 columns.
Yes, the value is the same for every row, since each one has a length of 2.

14. What is the function of String.join()? Explain the parameters it accepts.
String.join() is used to combine multiple pieces of text or String elements into a single String, using a specified delimiter.
```java
String.join(", ", penonton[0]);
```
Description:
", " is the separator between elements.
Audience[0] is the String array to be concatenated.
Result:
Amin, Bena

Experiment 1 Discussion Questions
1. What happens if `penonton[1] = null` and then `penonton[1].length` is called? Compare this with `penonton[1][0] = null`.

If using:
```java
penonton[1] = null;
System.out.println(penonton[1].length);
```
The program encounters a NullPointerException because the second line no longer points to an array.

Meanwhile:
```java
penonton[1][0] = null;
```
Only the first element in the second row has a null value. The array row remains available and can still be used.

2. Can `penonton.length` change after the array has been created?
No. The size of an array is fixed once it has been instantiated.
If you wish to increase the number of rows, you must create a new, larger array and copy the data from the previous array.

Experiment 2: Scanner and Loops for Input and Output of 2D Arrays
```java
import java.util.Scanner;
public class BIoskopwithscanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom;
        String nama, pilihan;
        String [][] penonton = new String[4][2];

        while (true){
            System.out.print("masukan nama: ");
            nama = sc.nextLine();
            System.out.print("masukan baris: ");
            baris = sc.nextInt();
            System.err.print("masukan kolom: ");
            kolom = sc.nextInt();
            sc.nextLine();

            penonton[baris - 1][kolom - 1] = nama;

            System.out.print("Input penonton lainnya? (Y/N): ");
            pilihan = sc.nextLine();

            if (pilihan.equalsIgnoreCase("n")){
                break;
            }
        }
        sc.close();
    }
}
```
```java
program results
masukan nama: zalian 
masukan baris: 3
masukan kolom: 1
Input penonton lainnya? (Y/N): y
masukan nama: deijin
masukan baris: 4
masukan kolom: 2
Input penonton lainnya? (Y/N): n
Experiment 2 Questions
```
1. Must the elements of an array be populated via a `Scanner` in sequential order, starting from index 0? Explain!
No. Seats can be filled based on the row and column numbers entered by the user.
For example, a user can directly fill the seat in the third row, second column, without needing to fill the preceding seats.

2. Modify the program to display the following menu:
Menu Function
1 Input spectator data
2 Display list of spectators
3 Exit
The program features three menu options: entering spectator information, displaying the list of spectators, and exiting.
Example implementation:
```java
import java.util.Scanner;

public class BioskopWithScanner {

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
```
```java
program results
=== MENU BIOSKOP ===
1. Input data penonton
2. Tampilkan daftar penonton
3. Exit
Pilih menu: 1
Masukkan nama: zalian
Masukkan baris: 4
Masukkan kolom: 2

=== MENU BIOSKOP ===
1. Input data penonton
2. Tampilkan daftar penonton
3. Exit
Pilih menu: 1
Masukkan nama: deijin
Masukkan baris: 3
Masukkan kolom: 1

=== MENU BIOSKOP ===
1. Input data penonton
2. Tampilkan daftar penonton
3. Exit
Pilih menu: 2
***     ***
***     ***
deijin  ***
***     zalian

=== MENU BIOSKOP ===
1. Input data penonton
2. Tampilkan daftar penonton
3. Exit
Pilih menu: 3
Program selesai.
```

3. Modify the program to handle row or column numbers that are out of bounds 
(e.g., row 7 or column 0).
```java
if (baris >= 1 && baris <= penonton.length &&
    kolom >= 1 && kolom <= penonton[baris - 1].length) {

    System.out.println("Nomor kursi tersedia.");

} else {

    System.out.println("Nomor baris atau kolom tidak tersedia.");

}
```
Explanation:
The program checks whether the row and column numbers are within the array bounds before accessing its elements

4. In menu 1, display a warning if the selected seat is already occupied by another spectator, 
then prompt for the row and column again.
Hint: An occupied seat can be checked using `spectators[row - 1][column - 1] != null`. 
You should also perform range checks against `spectators.length` for the row, 
and `spectators[row - 1].length` for the column.
```java
if (baris >= 1 && baris <= penonton.length &&
    kolom >= 1 && kolom <= penonton[baris - 1].length) {

    if (penonton[baris - 1][kolom - 1] == null) {

        penonton[baris - 1][kolom - 1] = nama;

        System.out.println("Data berhasil dimasukkan.");

    } else {

        System.out.println("Kursi sudah terisi.");

    }

} else {

    System.out.println("Nomor kursi tidak tersedia.");

}
```

5. In menu 2, if a seat is empty (`null`), display `***` in place of `null`.
Discussion Questions: If a user enters a letter when prompted for a row, `nextInt()` will throw an 
`InputMismatchException`. Try this, then discuss how the program should handle such input errors.
If the number of rows and columns for the seats is determined by the user at runtime, 
which part of the code would need to be changed? Why can’t the size of a 2D array be 
changed once it has been created?
```java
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
```
Experiment 2 Discussion Questions
1. How can one handle cases where a letter is entered instead of a number when prompted for a row or column?

Such errors can be handled by using `hasNextInt()` to check whether the user's input is an integer.
```java
Example:

if (sc.hasNextInt()) {

    baris = sc.nextInt();

} else {

    System.out.println("Input harus berupa angka.");

    sc.nextLine();

}
```
Thus, the program can provide a warning instead of simply terminating due to an InputMismatchException.

2. If the number of rows and columns is determined by the user, which part needs to be changed?
The array declaration must be changed to:
```java
System.out.print("Jumlah baris: ");
int jumlahBaris = sc.nextInt();

System.out.print("Jumlah kolom: ");
int jumlahKolom = sc.nextInt();

String[][] penonton = new String[jumlahBaris][jumlahKolom];
```
The loop must also use `penonton.length` and `penonton[i].length`.

The size of an array cannot be changed once it has been created, because Java determines the array's capacity during the instantiation process.

Experiment 3: 2D Arrays with Varying Row Lengths
```java
import java.util.Arrays;
public class Numbers01 {
    public static void main(String[] args) {
        

        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        
      
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }
        
        for (int i = 0; i < myNumbers.length; i++) {
        System.out.println("Panjang baris ke-" + (i + 1) + ": " +
        myNumbers[i].length);
        
        }
    }
}
```
```java
program results
[0, 0, 0, 0, 0]
[0, 0, 0]
[0]
Panjang baris ke-1: 5
Panjang baris ke-2: 3
Panjang baris ke-3: 1
```
Experiment 3 Questions
1. What is the function of `Arrays.toString()`?
Arrays.toString() is used to display all elements of a one-dimensional array in the form of a String.
```java
int[] angka = {1, 2, 3};

System.out.println(Arrays.toString(angka));
```
[1, 2, 3]

2. In Code 16, `Arrays.toString()` is called on `myNumbers[i]`. Change the call to `Arrays.toString(myNumbers)`, then compile and run the code. What is displayed? Explain.
The program will display an object representation of each row of the array, rather than the full numerical content.
This occurs because `myNumbers` is a two-dimensional array, where each element is itself another array.
To display the entire content of a two-dimensional array, it is more appropriate to use `Arrays.deepToString()`.

3. Also, execute `System.out.println(Arrays.deepToString(myNumbers));`. Compare the result with Code 16. Why is `deepToString()` necessary for a 2D array?
3. Why is `deepToString()` necessary for 2D arrays?
Because `Arrays.deepToString()` can display the full contents of nested arrays.
Example:
```java
System.out.println(Arrays.deepToString(myNumbers));
```
[[0, 0, 0, 0, 0], [0, 0, 0], [0]]

Meanwhile, Arrays.toString() only displays the object representation of the arrays contained within it.

4. What is the default value for an array element with the `int` data type?
The default value for the int data type is 0.
Example:
```java
int[] angka = new int[3];
System.out.println(Arrays.toString(angka));
```
[0, 0, 0]

5. Add the following code to display the length of each row. Compile and run it, then observe the results.
1 for (int i = 0; i < myNumbers.length; i++) {
2 System.out.println("Length of row " + (i + 1) + ": " + 
myNumbers[i].length);
3 }
Code 17: Length of each row
```java
for (int i = 0; i < myNumbers.length; i++) {

    System.out.println("Panjang baris ke-" + (i + 1)
            + ": " + myNumbers[i].length);

}
```
Panjang baris ke-1: 5
Panjang baris ke-2: 3
Panjang baris ke-3: 1

6. The `myNumbers` array has different lengths for each of its rows. Can the length of an array be modified after it has been instantiated? Explain.
No. The length of an array cannot be changed once it has been created.
However, we can replace one of the rows with a new array that has a different length.

7. Execute `myNumbers[0] = new int[7];` after instantiation, then print `myNumbers.length` and `myNumbers[0].length`. Which part changes? Why?
Discussion Questions: Execute the following code: `int[][] salinan = myNumbers; salinan[0][0] = 99; System.out.println(myNumbers[0][0]);`. Why does the value in `myNumbers` also change? How does this differ from copying the values ​​one by one using a loop?
If you want to correctly copy a 2D array, what should the copying code look like? Is `clone()` sufficient? Try testing this with an array that contains other arrays.

The number of rows remains 3, but the length of the first row changes from 5 to 7.
Example:
```java
myNumbers[0] = new int[7];

System.out.println(myNumbers.length);
System.out.println(myNumbers[0].length);
```
program results
3
7
Discussion Questions for Experiment 3
1. Why does the value in `myNumbers` also change when `salinan[0][0] = 99` is executed?

Because:
```java
int[][] salinan = myNumbers;
```
It does not create a new array; instead, it simply creates a copy variable that points to the same array as `myNumbers`.
Consequently, any changes made via this copy also affect `myNumbers`.

2. How does this differ from copying the values ​​one by one using a loop?
When using a loop, the array elements are copied into a new array, meaning that changes made to the copy do not affect the original array.

Example of copying:
```java
int[][] salinan = new int[myNumbers.length][];

for (int i = 0; i < myNumbers.length; i++) {

    salinan[i] = new int[myNumbers[i].length];

    for (int j = 0; j < myNumbers[i].length; j++) {

        salinan[i][j] = myNumbers[i][j];

    }
}
```
The code produces a separate copy, including each row of the array.
`clone()` alone is not sufficient to create a deep copy, as it only copies the row references.

Percobaan 4: Studi Kasus SIAKAD
```java
import java.util.Scanner;

public class SIAKAD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] nilai = new int[4][3];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0;
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = sc.nextInt();
                totalPerSiswa += nilai[i][j];
            }
            System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
        }

        System.out.println("\n====================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;
            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
            }
            System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
        }
    
        sc.close();
    }
}
```
```java
program results
Input nilai mahasiswa ke-1
Nilai mata kuliah 1: 65
Nilai mata kuliah 2: 76
Nilai mata kuliah 3: 87
Nilai rata-rata: 76.0
Input nilai mahasiswa ke-2
Nilai mata kuliah 1: 76
Nilai mata kuliah 2: 87
Nilai mata kuliah 3: 65
Nilai rata-rata: 76.0
Input nilai mahasiswa ke-3
Nilai mata kuliah 1: 65
Nilai mata kuliah 2: 57
Nilai mata kuliah 3: 98
Nilai rata-rata: 73.33333333333333
Input nilai mahasiswa ke-4
Nilai mata kuliah 1: 76
Nilai mata kuliah 2: 87
Nilai mata kuliah 3: 99
Nilai rata-rata: 87.33333333333333
====================================
Rata-rata nilai setiap mata kuliah:
Mata kuliah 1: 70.5
Mata kuliah 2: 76.75
Mata kuliah 3: 87.25
```
1. What if the number of students and the number of courses change? Modify the SIAKAD program so that the number of students and courses can be specified while the program is running.
Hint: Use `Scanner` to read these two values, then create an array using `new int[numberOfStudents][numberOfCourses]`. Ensure that all loops use the `.length` property rather than fixed numerical values.
```java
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
```
```java
program results
Jumlah mahasiswa: 2
Jumlah mata kuliah: 2
Mahasiswa ke-1
Nilai mata kuliah 1: 76
Nilai mata kuliah 2: 87
Rata-rata mahasiswa: 81.5
Mahasiswa ke-2
Nilai mata kuliah 1: 65
Nilai mata kuliah 2: 75
Rata-rata mahasiswa: 70.0
Rata-rata mata kuliah ke-1: 70.5
Rata-rata mata kuliah ke-2: 81.0
```
Discussion Question: In Code 20, the variable `totalPerSiswa` is declared inside the outer loop. What happens if the declaration is moved outside the loop? Explain using example values.
If the declaration and initialization of `totalPerSiswa` are moved outside the loop without resetting its value, the total from the previous student will be included in the calculation for the next student.

Example:
The first student has scores of 80, 70, and 90. The total is 240.
The second student has scores of 60, 70, and 80. The actual total should be 210.
If the total is not reset, the total for the second student becomes 450, resulting in an incorrect average.

Therefore, `totalPerSiswa` must be re-initialized to 0 at the beginning of each iteration for a student.
If there are entries that have not been filled (defaulting to 0), how does this affect the average? Discuss whether the program should distinguish between "not filled" and "a value of 0."

A value of 0 will be included in the total, which lowers the average.
Furthermore, the program cannot inherently distinguish between a score of 0 that was explicitly assigned and a score that has not yet been entered.
To address this, the program needs to use an additional indicator—for example, a boolean array—to track whether a value has been entered.

Independent Assignment (75 minutes)
```java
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
```
```java
=== PROGRAM HASIL SURVEI ===

Responden ke-1
Pertanyaan 1 (1-5): 1
Pertanyaan 2 (1-5): 2
Pertanyaan 3 (1-5): 3
Pertanyaan 4 (1-5): 1
Pertanyaan 5 (1-5): 2
Pertanyaan 6 (1-5): 
3

Responden ke-2
Pertanyaan 1 (1-5): 2
Pertanyaan 2 (1-5): 1
Pertanyaan 3 (1-5): 2
Pertanyaan 4 (1-5): 3
Pertanyaan 5 (1-5): 4
Pertanyaan 6 (1-5): 3

Responden ke-3
Pertanyaan 1 (1-5): 4
Pertanyaan 2 (1-5): 5
Pertanyaan 3 (1-5): 3
Pertanyaan 4 (1-5): 2
Pertanyaan 5 (1-5): 1
Pertanyaan 6 (1-5): 2

Responden ke-4
Pertanyaan 1 (1-5): 1
Pertanyaan 2 (1-5): 2
Pertanyaan 3 (1-5): 3
Pertanyaan 4 (1-5): 4
Pertanyaan 5 (1-5): 5
Pertanyaan 6 (1-5): 6
Nilai harus antara 1 sampai 5!
Pertanyaan 6 (1-5): 3

Responden ke-5
Pertanyaan 1 (1-5): 2
Pertanyaan 2 (1-5): 3
Pertanyaan 3 (1-5): 4
Pertanyaan 4 (1-5): 2
Pertanyaan 5 (1-5): 4
Pertanyaan 6 (1-5): 5

Responden ke-6
Pertanyaan 1 (1-5): 6
Nilai harus antara 1 sampai 5!
Pertanyaan 1 (1-5): 5 
Pertanyaan 2 (1-5): 2
Pertanyaan 3 (1-5): 3
Pertanyaan 4 (1-5): 1
Pertanyaan 5 (1-5): 3
Pertanyaan 6 (1-5): 1

Responden ke-7
Pertanyaan 1 (1-5): 3
Pertanyaan 2 (1-5): 4
Pertanyaan 3 (1-5): 2
Pertanyaan 4 (1-5): 4
Pertanyaan 5 (1-5): 2
Pertanyaan 6 (1-5): 1

Responden ke-8
Pertanyaan 1 (1-5): 2
Pertanyaan 2 (1-5): 3
Pertanyaan 3 (1-5): 1
Pertanyaan 4 (1-5): 2
Pertanyaan 5 (1-5): 3
Pertanyaan 6 (1-5): 1

Responden ke-9
Pertanyaan 1 (1-5): 4
Pertanyaan 2 (1-5): 3
Pertanyaan 3 (1-5): 5
Pertanyaan 4 (1-5): 4
Pertanyaan 5 (1-5): 3
Pertanyaan 6 (1-5): 2

Responden ke-10
Pertanyaan 1 (1-5): 1
Pertanyaan 2 (1-5): 3
Pertanyaan 3 (1-5): 1 
Pertanyaan 4 (1-5): 2
Pertanyaan 5 (1-5): 3
Pertanyaan 6 (1-5): 4

=== RATA-RATA SETIAP RESPONDEN ===
Responden ke-1: 2.0
Responden ke-2: 2.5
Responden ke-3: 2.8333333333333335
Responden ke-4: 3.0
Responden ke-5: 3.3333333333333335
Responden ke-6: 2.5
Responden ke-7: 2.6666666666666665
Responden ke-8: 2.0
Responden ke-9: 3.5
Responden ke-10: 2.3333333333333335

=== RATA-RATA SETIAP PERTANYAAN ===
Pertanyaan ke-1: 2.5
Pertanyaan ke-2: 2.8
Pertanyaan ke-3: 2.7
Pertanyaan ke-4: 2.5
Pertanyaan ke-5: 3.0
Pertanyaan ke-6: 2.5

=== RATA-RATA KESELURUHAN ===
Rata-rata survei: 2.6666666666666665
```
1. Mention two real-world situations that are suitable for modeling using a 2D array.
The first example is a table of student grades.
- Rows: students.
- Columns: courses.
The second example is cinema seating.
- Rows: rows of seats.
- Columns: seat positions.
2. What is the difference between a square 2D array and a jagged array?
A square 2D array has the same number of columns in every row.

Example:
```java
int[][] angka = new int[3][3];
```
A jagged array has a different number of columns in each row.
```java
int[][] angka = new int[3][];

angka[0] = new int[5];
angka[1] = new int[3];
angka[2] = new int[1];
```
3. Where do index errors most frequently occur? How can they be prevented?
Index errors typically occur when accessing an array element using a row or column number that exceeds the array's capacity.
How to prevent them:
 Use indices starting from 0.
 Use `.length` to determine the size of the array.
 Check index boundaries before accessing an element.
 Ensure that the index value is not negative.