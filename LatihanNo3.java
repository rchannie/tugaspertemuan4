/*
Latihan No.3
Muhammad Raditya Santosa_2409461

Buatlah algoritma dalam bahasa Java, menghitung n!, dimana n>=0, 0!=1, dengan
tampilan sebagai berikut, jika diinput n=5, maka keluarannya harus 5!=5*4*3*2*1=120
*/

import java.util.Scanner;

public class LatihanNo3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;
        long factorial = 1;

        System.out.print("Masukkan nilai n (n >= 0): ");
        n = input.nextInt();

        if (n >= 0) {
            System.out.print(n + "! = ");
            for (int i = n; i > 0; i--) {
                factorial *= i;
                System.out.print(i);
                if (i > 1) {
                    System.out.print("*");
                }
            }
            System.out.println(" = " + factorial);
        } else {
            System.out.println("Input tidak valid. n harus lebih besar atau sama dengan 0.");
        }

        input.close();
    }
}