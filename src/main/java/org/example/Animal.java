package org.example;

public class Animal implements Cuidados {
    private String especie;
    private String nombre;
    private int edad;
    private boolean estado;

    public Animal(String nombre, int edad, String especie) {
        this.especie = especie;
        this.nombre = nombre;
        this.edad = edad;
        this.estado = false;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < 0 || edad > 30) {
            System.out.println("Edad no válida: debe estar entre 0 y 30");
        } else {
            this.edad = edad;
        }
    }

    @Override
    public String getNombre () {
        return nombre;
    }

    @Override
    public void alimentar() {
        System.out.println(nombre + " ha comido 🍖");
    }

    public String getEspecie() {
        return especie;
    }

    public boolean isEstado() {
        return estado;
    }

    public void adoptar() {
        if (!estado) {
            estado = true;
            System.out.println("¡" + nombre + " ha encontrado un hogar!");
        } else {
            System.out.println(nombre + " ya tenía familia");
        }
    }

    @Override
    public String toString() {
        String textoEstado;
        if (estado) {
            textoEstado = "Adoptado \uD83C\uDFE0";
        } else {
            textoEstado = "En adopción 🐾";
        }
        return especie + " - Nombre: " + nombre + " (edad: " + edad + ") " + textoEstado;
    }
}
