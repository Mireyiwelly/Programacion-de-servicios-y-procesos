package gva.psp;

import java.io.File;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        File dir = new File("D:\\Clase\\DamDaw\\psp\\Threats\\WordCountingGroup\\src\\main\\java\\files");
        File[] files = dir.listFiles((d, name) ->name.endsWith(".txt"));

        ThreadGroup FileProcessorGroup = new ThreadGroup("Files Processor Group");

        for(File file: files){
            Thread t = new Thread(FileProcessorGroup, new FileProcessor(file));
            t.start();
        }

        while(FileProcessorGroup.activeCount() > 0){
            try{
                Thread.sleep(100);
                System.out.println("There are "+ FileProcessorGroup.activeCount()+ " files pending to be processed");
            }catch (InterruptedException e){

            }
        }
        System.out.println("All files have been processed");
    }
}