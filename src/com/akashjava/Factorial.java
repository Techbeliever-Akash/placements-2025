package com.akashjava;

import java.util.Scanner;

class Factorial{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int n = s.nextInt();
        int fact = 1;
        for(int i=1; i<=1; i++){
            fact=fact*i;
        }

        if (n<0){
            fact=1;
        }
        System.out.println(fact);


    }
}