package com.akashjava;

import java.util.Scanner;

public class Appraisal {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Salary : ");
        double sal=s.nextInt();
        System.out.print("Enter Rating : ");
        float r = s.nextFloat();
        if (sal<=0||r<1||r>5){
            System.out.println("Invalid Input");
        }
        else if(r>=1 && r<=3){
            sal=sal+sal*(10.0/100.0);
        }
        else if(r>=3.1 && r<=4){
            sal=sal+sal*(25.0/100.0);
        }
        else if (r>=4.1 && r<=5){
            sal=sal+sal*(30.0/100.0);
        }
        System.out.println(sal);

    }
}