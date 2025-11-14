package gva.psp;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)  {

        MyCounterThread t = new MyCounterThread();
        t.start();
        System.out.println("Hello!!");
    }
}