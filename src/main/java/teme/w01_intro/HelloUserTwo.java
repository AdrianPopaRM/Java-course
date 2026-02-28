package teme.w01_intro;

import java.util.Scanner;

public class HelloUserTwo {
    public static void main(String[] args) {

        Scanner myObj = new Scanner(System.in);
        System.out.println("Enter your name and age:");

        String name = myObj.nextLine();
        int age = myObj.nextInt();

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
