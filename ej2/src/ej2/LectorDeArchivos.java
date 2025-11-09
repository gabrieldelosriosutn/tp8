/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej2;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;

/**
 *
 * @author delosrios
 */
public class LectorDeArchivos {
    public void leerArchivo(String path) {
        try {
            URL url = getClass().getResource(path);
            BufferedReader reader = new BufferedReader(new FileReader((url != null ? url.getPath() : path)));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();
        } catch(FileNotFoundException e){
            System.out.println("Error: el archivo no pudo ser encontrado");
        } catch(IOException e) {
            System.out.println("Error: error de entrada/salida");
        }
    }
    
    public void leerArchivoWithResources(String path) {
        URL url = getClass().getResource(path);
        try(BufferedReader reader = new BufferedReader(new FileReader((url != null ? url.getPath() : path)));) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch(IOException e) {
            System.out.println("Error: error de entrada/salida");
        }
    }
}
