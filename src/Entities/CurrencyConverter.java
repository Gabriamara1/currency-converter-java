package Entities;

public class CurrencyConverter {
    private double dollarRate;
    private double iofRate;


    public CurrencyConverter(double dollarRate, double iofRate) {
        this.dollarRate = dollarRate;
        this.iofRate = iofRate;
    }

    public double convert(double dollars) {

        return (dollars * dollarRate) + (dollars * dollarRate * iofRate / 100);


    }

}




