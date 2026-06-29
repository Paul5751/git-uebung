package de.fhdw.uebung_1;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("4 ist gerade: " + isNumberEven(4));
        System.out.println("5 ist gerade: " + isNumberEven(5));

    }

    public static boolean isNumberEven(int n){
        if(n % 2 == 0){
            return true;
        }
        return false;
    }
}