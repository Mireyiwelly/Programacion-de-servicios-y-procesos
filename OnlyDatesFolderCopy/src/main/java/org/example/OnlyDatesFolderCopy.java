package org.example;

import org.example.RegexReader;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

//Clase principal del programa, en ella cogeremos una carpeta elegida, miraremos todos sus archivos y solo los que
//contengan alguna fecha en su interior se copiarán a una carpeta llamada Dates que crearemos nosotros y eliminaremos
//si ya ha sido creada previamente jeje. :)
public class OnlyDatesFolderCopy {

    public static void main(String[] args) {
        File carpetaPrincipal = new File("prueba/");
        File carpetaFinal = new File("Dates/");
        String regex = ".*\\d{2}/\\d{2}/(\\d{2}|\\d{4}).*";
        RegexReader regexReader = new RegexReader(regex);

        //Comprobamos que la carpeta existe, no esta vacia y sea un directorio.
        if (carpetaPrincipal != null && carpetaPrincipal.exists() && carpetaPrincipal.isDirectory()) {

            //Si la carpeta dates exsite, la eliminamos
            if (carpetaFinal.exists()) {
                deleteFolder(carpetaFinal);
            }
            // Creamos la carpeta dates
            Path nueva = Paths.get("Dates");
            try {
                Files.createDirectory(nueva);
                System.out.println("Carpeta creada con exito.");
            } catch (Exception e) {
                System.out.println("No se pudo crear la carpeta: " + e.getMessage());
            }

            File[] archivos = carpetaPrincipal.listFiles();

            if (archivos != null) {
                for (File f : archivos) {
                    if (regexReader.containsDate(f)) {
                        try {
                            File destino = new File(carpetaFinal, f.getName());
                            Files.copy(f.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
                            System.out.println("El archivo  " + f.getName() + " ha sido copiado con éxito");
                        } catch (IOException e) {
                            System.err.println("Error copiando el archivo: " + f.getName());
                        }
                    } else {
                        System.out.println("El archivo  " + f.getName() + " no contiene fechas");
                    }
                }
            }
        } else {
            System.out.println("La carpeta de origen no existe o no es válida.");
        }
    }
    //Función para eliminar la carpeta borrando los archivos de dentro.
    private static void deleteFolder(File folder) {
        File[] files = folder.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isDirectory()) {
                    deleteFolder(f);
                } else {
                    f.delete();
                }
            }
        }
        folder.delete();
    }
}

