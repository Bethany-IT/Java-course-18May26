package com.example.bethapp_javacourse18may26;
import static java.lang.Math.*;
import java.text.NumberFormat;
import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {

        String role = "developer";
        switch (role) {
            case "admin":
                System.out.println("You are an admin");
                break;
            case "moderator":
                System.out.println("You are a moderator");
                break;
            case "programmer":
            case "developer":
                System.out.println("You are a software engineer");
                break;
            default:
                System.out.println("You are a guest");
        }
// DRY
    }
    }
