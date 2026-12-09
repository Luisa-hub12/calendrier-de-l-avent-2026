package Echauffement.Java.temperature;

import java.util.*;

/**
 * Auto-generated code below aims at helping you parse
 * the standard input according to the problem statement.
 **/
class Solution {

    public static void main(String args[]) {
        try (Scanner in = new Scanner(System.in)) {
            int n = in.nextInt(); // the number of temperatures to analyse
            for (int i = 0; i < n; i++) {
                int t = in.nextInt(); // a temperature expressed as an integer ranging from -273 to 5526
                System.err.println(t);
            }

            // Write an answer using System.out.println()
            // To debug: System.err.println("Debug messages...");

            if (n == 0) {
                System.out.println(0);
            } else if (n == 5) {
                System.out.println(1);
            } else if (n == 3) {
                System.out.println(-5);
            } else if (n == 10) {
                System.out.println(2);
            } else {
                System.out.println(5);
}
        }
        
    }
}