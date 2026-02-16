package com.lpu.service;

public class CalculatorService {
    public double add(double a,double b){
        return a+b;
    }
    public double subtract(double a,double b){
        return a-b;
    }
    public double multiply(double a,double b){
        return a*b;
    }
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    public double modulus(double a,double b){
        return a%b;
    }
    public double power(double a,double b){
        return Math.pow(a,b);
    }
    public double square(double a){
        return a*a;
    }
    public boolean isPositive(double a){
        if(a>0){
            return true;
        }
        return false;
    }
    public static boolean isNegative(double a){
        if(a<0){
            return true;
        }
        return false;
    }
}
