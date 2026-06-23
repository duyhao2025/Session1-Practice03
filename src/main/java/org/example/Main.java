package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập phân số thứ nhất
        System.out.print("Nhập tử số phân số thứ nhất (a): ");
        int a = scanner.nextInt();

        System.out.print("Nhập mẫu số phân số thứ nhất (b): ");
        int b = scanner.nextInt();

        // Nhập phân số thứ hai
        System.out.print("Nhập tử số phân số thứ hai (c): ");
        int c = scanner.nextInt();

        System.out.print("Nhập mẫu số phân số thứ hai (d): ");
        int d = scanner.nextInt();

        // Tính tổng hai phân số
        int tuSo = a * d + b * c;
        int mauSo = b * d;

        // In kết quả
        System.out.println("Tổng hai phân số là: " + tuSo + "/" + mauSo);

        scanner.close();
    }
}