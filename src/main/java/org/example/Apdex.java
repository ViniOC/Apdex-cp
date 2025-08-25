package org.example;

public class Apdex {


    public double calculate(double satisfatorio, double toleravel, double totalAmostra) {

        double result;
        result = (satisfatorio+(toleravel/2))/totalAmostra;


        return result;
    }
}
