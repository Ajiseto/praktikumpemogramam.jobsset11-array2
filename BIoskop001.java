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