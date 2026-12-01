package com.iot.exception_optional.bai1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public void divide(int a, int b) {
        try{
            if(b==0) {
                throw new ArithmeticException("B is not 0!");
            }
            System.out.println("Ket qua la: " + a/b);
        } catch (ArithmeticException arithmeticException){
            System.out.println("Error: " + arithmeticException.getMessage());
        } finally {
            System.out.println("Ket thuc hoat dong cua method.");
        }
    }

    // Checked Exception: ke thua Exception
    // Bắt buộc phải khai báo throws hoặc xử lý bằng try-catch tại compile time
    public void readFileChecked (String filePath){
        Scanner scanner = null;
        try{
            File file = new File(filePath);
            scanner = new Scanner(file);
            while (scanner.hasNextLine()){
                System.out.println(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("[Checked Exception] Khong tim thay file: " + e.getMessage());
        } finally {
            if (scanner != null){
                scanner.close();
            }
            System.out.println("Ket thuc qua trinh doc file");
        }
    }

    //Unchecked Exception: ke thua tu RuntimeException
    // Trinh bien dich khong bat buoc try.catch, thuong do loi logic hoac null/index
    public void readConfigUnchecked(String rawConfig){
        //Neu rawConfig == null se nem NullPointerException (Unchecked Exception)

        String trimmed = rawConfig.trim();
        System.out.println("Config: " + trimmed);
    }
    public static void main(String[] args) {
        Main app = new Main();
        app.divide(10,5);
        app.divide(10,0);

        app.readFileChecked("config.txt");

        try {
            app.readConfigUnchecked(null);
        } catch (NullPointerException ex) {
            System.out.println("[Unchecked Exception] Loi du lieu null khi doc config: " + ex);
        }
    }

}
