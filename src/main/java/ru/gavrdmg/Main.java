package ru.gavrdmg;


public class Main {

    private static String msg="Hello qa.guru!!!!!!!!!!";

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf(getMessage());
    }

    private static String getMessage()
    {
        return msg;
    }
}