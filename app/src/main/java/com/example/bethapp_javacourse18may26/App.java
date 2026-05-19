package com.example.bethapp_javacourse18may26;
import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
        String input = "";
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter an input: ");
            input = scanner.nextLine().toLowerCase().trim();
            if (!input.equals("quit")) {
                continue;
            }
            System.out.println(input);
            if (input.equals("quit")) {
                break;
            }
        }

    }
}