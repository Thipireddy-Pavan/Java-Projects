package com.pa1;
import java.util.Scanner;

public class Application{
    public static void main(String[] args) {
        System.out.println("Hello World");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        System.out.println("I am "+name);
    }
}