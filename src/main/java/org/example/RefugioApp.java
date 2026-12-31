package org.example;

//=== Añadir los import para crear listas y arrays ===

import java.util.ArrayList;
import java.util.List;

public class RefugioApp {
    public static void main(String[] args) {

        //=== Crear animales del refugio ===

        Animal kobu = new Animal("Kobu", 12, "Perro");
        Animal diana = new Animal("Diana", 0, "Gato");
        Animal odin = new Animal("Odín", 13, "Perro");
        Animal rumi = new Animal("Rumi", 2, "Gato");
        Animal sidi= new Animal("Sidi", 1, "Gato");

        System.out.println(kobu);

        System.out.println("________________________________");

        //=== Cambiar el estado de Kobu ===

        kobu.adoptar();
        kobu.adoptar();
        System.out.println(kobu);

        System.out.println("________________________________");

        //=== Cambiar la edad de Kobu ===

        kobu.setEdad(40);
        kobu.setEdad(13);
        System.out.println(kobu);

        System.out.println("________________________________");

        //=== Crear una lista de animales ===

        List<Animal> animales = new ArrayList<>();
        animales.add(kobu);
        animales.add(diana);
        animales.add(odin);
        animales.add(rumi);
        animales.add(sidi);

        //=== Listado y recuento de animales ===

        for (Animal a : animales) {
            System.out.println(a);
        }

        System.out.println("En el refugio hay " + animales.size() + " animales");

        System.out.println("________________________________");

        //=== Animales sin adoptar ===

        System.out.println("Animales que buscan hogar:");
        for (Animal a : animales) {
            if (!a.isEstado()) {
                System.out.println("  - " + a.getNombre() + " (" + a.getEspecie() + ", " + a.getEdad() + " años)");
            }
        }

        System.out.println("________________________________");

        //=== Lista de gatos en el refugio ===

        int gatos = 0;

        for (Animal g : animales) {
            if (g.getEspecie().equals("Gato")) {
                gatos++;
            }
        }

        System.out.println("Hay " + gatos + " gatos en el refugio");

        System.out.println("________________________________");

        //=== Edad media de los animales===

        double suma = 0;

        for (Animal a : animales) {
            suma = suma + a.getEdad();
        }

        double media = suma / animales.size();

        System.out.println("Edad media de los animales: " + media);

        System.out.println("________________________________");

        //=== Marcar adopciones ===

        animales.get(0).adoptar();
        animales.get(2).adoptar();

        System.out.println("Lista de animales actualizada: ");

        for (Animal a : animales) {
            System.out.println(a);
        }

        System.out.println("En el refugio hay " + animales.size() + " animales");

        System.out.println("________________________________");

        //=== Eliminar de la lista los adoptados ===

        System.out.println("Lista de animales tras las adopciones: ");

        animales.remove(2);
        animales.remove(0);

        for (Animal a : animales) {
            System.out.println(a);
        }

        System.out.println("En el refugio hay " + animales.size() + " animales");

        System.out.println("________________________________");

        //=== Comidas de lo animales ===

        System.out.println("Ronda de comida:");

        for (Animal a : animales) {
            a.alimentar();
        }

        System.out.println("________________________________");

        //=== Cuidados de plantas y animales ===

        Planta albahaca = new Planta ("Albahaca");

        List<Cuidados> ronda = new ArrayList<>();
        ronda.add(rumi);
        ronda.add(sidi);
        ronda.add(albahaca);

        for (Cuidados c : ronda) {
            c.alimentar();
        }
    }
}
