package camilacastro;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Libro> biblioteca = new ArrayList<>();

        Manga manga1 = new Manga("One Piece", "Eiichiro Oda", 6, 2, 105, "Eiichiro Oda");
       
        Manga manga2 = new Manga("Attack on Titan", "Hajime Isayama", 5, 1, 34, "Hajime Isayama");
        
        AudioLibro audio1 = new AudioLibro("El Poder del Ahora", "Eckhart Tolle", 4, 1, 210, "José Posada");
        
        AudioLibro audio2 = new AudioLibro("Cien Años de Soledad", "Gabriel García Márquez", 3, 2, 480, "Miguel Ángel Jenner");

        biblioteca.add(manga1);
       
        biblioteca.add(manga2);
        
        biblioteca.add(audio1);
       
        biblioteca.add(audio2);


        System.out.println("intentando prestar el manga: " + manga1.getTitulo());
       
        if (manga1.prestamo()) {
           
        	System.out.println(" -----PRESTAMOS APROBADO-----. .Prestados Actualmente: " + manga1.getPrestados());
        
        } else {
           
        	System.out.println("No hay ejemplares");
      
        }

        System.out.println("Intentando prestar el audiolibro: " + audio2.getTitulo());
        
        if (audio2.prestamo()) {
           
        	System.out.println("Préstamo aprobado");
        
        } else {
           
        	System.out.println("No quedan ejemplares libres de este audiolibro.");
        }

        System.out.println("Devolviendo un ejemplar de: " + manga2.getTitulo());
       
        if (manga2.devolucion()) {
          
        	System.out.println("Devolución exitosa Prestados actualmente: " + manga2.getPrestados());
       
        } else {
          
        	System.out.println("Este libro no tenía ejemplares prestados.");
        }

        System.out.println(" MODIFICANDO ATRIBUTO ESPECÍFICO..............");
       
        System.out.println("Narrador original de 'Hábitos Atómicos': " + audio1.getNarrador());
        
        audio1.setNarrador("Alejandro Jodorowsky");
        
        System.out.println("Nuevo narrador asignado con éxito: " + audio1.getNarrador());

        System.out.println(" EsTAdo final de los libros ");
       
        for (Libro libro : biblioteca) {
        
        	System.out.println(libro.toString());
      
        }
    }
}