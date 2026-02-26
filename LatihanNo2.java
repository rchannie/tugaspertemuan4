/* Latihan No.2
Muhammad Raditya Santosa_2409461

Buatlah algoritma dalam bahasa Java, menampilkan banyaknya bilangan ganjil dari
batasAwal dan batasAkhir yang diinput dari alat masukan.
*/

import java.util.Scanner;

public class LatihanNo2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int batasAwal, batasAkhir, countGanjil = 0;

        System.out.print("Masukkan batas awal: ");
        batasAwal = input.nextInt();

        System.out.print("Masukkan batas akhir: ");
        batasAkhir = input.nextInt();

        if (batasAwal <= batasAkhir) {
            for (int i = batasAwal; i <= batasAkhir; i++) {
                if (i % 2 != 0) {
                    countGanjil++;
                }
            }
            System.out.println("Banyaknya bilangan ganjil antara " + batasAwal + " dan " + batasAkhir + ": " + countGanjil);
        } else {
            System.out.println("Input tidak valid. Batas awal harus kurang dari atau sama dengan batas akhir.");
        }

        input.close();
    }
}
