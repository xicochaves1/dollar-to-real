package application;
import util.CurrencyConverter;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("what is the dollar price?");
        double dollarPrice = sc.nextDouble();
        System.out.println("how many dollars will be bought");
        double dollarQuantity = sc.nextDouble();
        double result = CurrencyConverter.dolarToreal(dollarQuantity, dollarPrice);
        System.out.printf("Amount to be paid in reais = %.2f%n", result);

    }
}
