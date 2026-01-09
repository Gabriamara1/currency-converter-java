package Application;
import java.util.Locale;
import java.util.Scanner;

import Entities.CurrencyConverter;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double iof = 6;
        System.out.print("What is the dollar price? ");
        double price = sc.nextDouble();
        System.out.print("How many dollars will be bought? " );
        double dol = sc.nextDouble();


        CurrencyConverter cur = new CurrencyConverter(price, iof);
        double amount = cur.convert(dol);
        System.out.printf("Amount to be paid in reais: %.2f%n", amount);

        sc.close();
    }
}
