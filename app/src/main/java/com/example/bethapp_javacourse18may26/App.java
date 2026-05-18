package com.example.bethapp_javacourse18may26;
import android.graphics.Point;

import java.awt.*;
import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        int[][] numbers = {
                { 3, 4, 7 },
                { 9, 0, -3 }
        };
        System.out.println(numbers[1][2]);
        System.out.println(numbers.length);
        System.out.println(Arrays.deepToString(numbers));

    }
}
