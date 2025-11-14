package gva.psp;

import javax.annotation.processing.Processor;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String ruta = args[0];

        String[] cmd = {"cmd.exe", "/c" ,"dir ", ruta ," *.png"};
        String line = "";
        ProcessBuilder pb = new ProcessBuilder(cmd);

        try{
            Process p = pb.start();
            BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
            System.out.println("Process output:");
            while((line = br.readLine()) != null)
                System.out.println(line);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}