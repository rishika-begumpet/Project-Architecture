package com.stschool.architecture;

import com.stschool.architecture.model.Product;
import com.stschool.architecture.ui.CustomerUI;
import com.stschool.architecture.ui.ProductUI;
import com.stschool.architecture.util.ScannerUtil;

import java.util.Scanner;

public class MainMenu {
    private static final ProductUI productUI = new ProductUI();

    public static boolean mainMenu() {
        Scanner scanner = ScannerUtil.getScanner();
        boolean choose = true;
        while (choose) {
        System.out.println("Welcome to the Ecommerce App :");
        System.out.println("1.Register ");
        System.out.println("2.Login ");
        System.out.println("3.Exit ");
        System.out.println("Enter your choice:");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                try {
                    productUI.addProduct();
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
                break;
            case 2:
                System.out.println("Login");
                break;
            case 3:
                System.out.println("Exit");
                break;

            default:
                System.out.println("Invalid choice");
                break;
        }
            System.out.println("Do you want to continue?");
            System.out.println("true / false");
            choose = scanner.nextBoolean();
        }
        return false;
        }
}
