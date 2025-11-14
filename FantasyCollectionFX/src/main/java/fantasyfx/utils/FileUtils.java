package fantasyfx.utils;

import fantasyfx.model.Item;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class FileUtils {

    static final String FICHERO = "items.txt";

    //Método de lectura del fichero y creación de objetos item
    public static List<Item> loadItems(){
        List<Item> items = new ArrayList<>();
        try {
            return Files.lines(Paths.get(FICHERO))
                    .map(s -> {
                        return new Item(
                                s.split(";")[0],
                                s.split(";")[1],
                                s.split(";")[2],
                                s.split(";")[3],
                                LocalDate.parse(s.split(";")[4], DateTimeFormatter.ofPattern("yyyy-MM-dd"))
                        );
                    })
                    .toList();
        }
         catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    //Método para guardar los items creados en el fichero.
    public static void saveItems(List<Item> items){
        try(PrintWriter pw = new PrintWriter(FICHERO)){
            for(Item i: items)
                pw.println(i.toFile());
        }catch (IOException e){
            System.err.println("ERROR writing file: " + e.getMessage());
        }

    }
}
