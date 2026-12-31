package org.example;

public class Planta implements Cuidados{
    private String nombre;

    public Planta(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public void alimentar() {
        System.out.println("Has regado la planta " + nombre + " 💧");
    }
}
