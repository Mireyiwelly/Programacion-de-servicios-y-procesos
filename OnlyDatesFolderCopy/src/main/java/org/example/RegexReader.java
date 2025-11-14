package org.example;

import java.io.*;
import java.nio.file.Files;
import java.util.regex.Pattern;

//Clase RegexReader en la que comprobaremos las fechas con los patrones regex :)
public class RegexReader {

    private Pattern pattern;

    public RegexReader(String regex) {
        this.pattern = Pattern.compile(regex);
    }

    // Función para saber si un archivo contiene fechas o no.
    public boolean containsDate(File file) {
        if (!file.isFile()) return false;
        try {
            String content = Files.readString(file.toPath());
            return pattern.matcher(content).find();
        } catch (IOException e) {
            System.err.println("Error leyendo el archivo: " + file.getName());
            return false;
        }
    }
}
