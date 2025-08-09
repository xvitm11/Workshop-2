package src.pl.coderslab;

import org.apache.commons.lang3.StringUtils;
import java.util.Scanner;

public class StringCheckExample {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Zadej text:");
        String vstup = scanner.nextLine();

        checkString(vstup);
    }

    public static void checkString(String str) {
        if (StringUtils.isBlank(str)) {
            System.out.println("✅ String je prázdný nebo obsahuje jen mezery.");
        } else {
            System.out.println("ℹ️ String není prázdný. Zadal jsi: " + str);
        }
    }
}
