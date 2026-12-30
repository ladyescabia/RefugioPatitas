package org.example;

public class Animal {
    private String nombre;
    private int edad;
    private String especie;
    private boolean estado;

    public Animal(String nombre, int edad, String especie) {
        this.nombre = nombre;
        this.edad = edad;
        this.especie = especie;
        this.estado = false;
    }

    public int getedad() {
        return edad;
    }

    public void setedad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("La edad no puede ser negativa");
        }
    }

    public void setedad(int edad) {
        if (edad < 30) {
            this.edad = edad;
        } else {
            System.out.println("Máximo de edad superado");
        }
    }

    @Override
    public String toString() {
        return especie + "- Nombre: " + nombre + " (edad: " + edad + ") Adoptado: " + estado;
    }
}
