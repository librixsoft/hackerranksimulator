import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            // --- INICIO DE TU LÓGICA (Lo que pegas en HackerRank) ---
            int n = scanner.nextInt();
            int sum = 0;
            for (int i = 0; i < n; i++) {
                if (scanner.hasNextInt()) {
                    sum += scanner.nextInt();
                }
            }
            System.out.println(sum);
        }
        scanner.close();
    }
}
