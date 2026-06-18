package util;

public class CurrencyConverter {

    public static double IOF = 0.06;

    public static double dolarToreal(double dolarprice, double dollarquantity){
        return  dolarprice * dollarquantity * (1.0 + IOF);

    }
}
