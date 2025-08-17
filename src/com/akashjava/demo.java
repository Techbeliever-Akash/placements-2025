package com.akashjava;

import java.util.Scanner;

public class demo {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter n");
        int n = s.nextInt();
        int i,sum=0;
        for(i=1;i<n;i++) {
            if(n%1==0) {
                sum = sum + i;
            }

        }
        if(n==sum) {
            System.out.println("Perfect Number");
        } else {
            System.out.println("Not a perfect Number");
        }
    }
}
