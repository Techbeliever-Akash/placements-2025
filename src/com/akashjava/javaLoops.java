package com.akashjava;

public class javaLoops {
    public static void main(String[] args) {
        /*int i = 0;
        /*while (i == 0){
            System.out.println("hello world");
        }
        while (i < 10){
            System.out.println("Hello world");
            i = i + 1;
        }*/
        for (int j = 1; j <= 10; j++){
            System.out.println(j);
        }

        for (int k = 1; k <= 100000; k = k * 10){
            System.out.println(k);
        }

        for (int j = 1, k = 1; k <= 7; j = j * 10, k++){
            System.out.println(j);
        }

        for (int i = 1, j = 1; j <= 10; i = i * 7, j++)
        System.out.println(i);
    }
}
