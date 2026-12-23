package com.stschool.architecture.util;
import java.util.Scanner;
public class ScannerUtil {
    private static Scanner scanner = null;

    public static Scanner getScanner() {
        if (scanner == null) {
             scanner = new Scanner(System.in);
        }
        return scanner;
    }


    public static void closed() {
        scanner.close();
    }
}
