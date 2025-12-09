package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Age: ");
        int age = input.nextInt();
        int yearsTill100 = 100 - age;
        System.out.print("You have " + yearsTill100 + " years left until you are 100!");
    }
}