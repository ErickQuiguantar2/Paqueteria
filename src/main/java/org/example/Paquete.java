package org.example;

/*
 * Author: Erick Sanguña, Jonathsn Pardo
 * Fecha: 27/10/2025
 */
/* Define los atributos comunes a tods
 * Envio
 * y los metodos compartidos Atributos
 */
public abstract class Paquete {
    // Atributos privados
    private double peso; // kg
    private double largo; // cm
    private double ancho; // cm
    private double alto; // cm
    private String contenido;

    // Constructor con validación
    public Paquete(double peso, double largo, double ancho, double alto, String contenido) {
        if (peso < 0.01 || peso > 50.0)
            throw new IllegalArgumentException("Peso inválido. Debe estar entre 0.01 y 50 kg.");
        if (largo < 1 || largo > 200 || ancho < 1 || ancho > 200 || alto < 1 || alto > 200)
            throw new IllegalArgumentException("Dimensiones inválidas. Cada dimensión debe estar entre 1 y 200 cm.");
        if (contenido == null || contenido.trim().isEmpty())
            throw new IllegalArgumentException("Contenido no puede estar vacío.");

        this.peso = peso;
        this.largo = largo;
        this.ancho = ancho;
        this.alto = alto;
        this.contenido = contenido;
    }

    // Getters
    public double getPeso() { return peso; }
    public double getLargo() { return largo; }
    public double getAncho() { return ancho; }
    public double getAlto() { return alto; }
    public String getContenido() { return contenido; }

    // (Opcional) Setters con validación
    public void setPeso(double peso) {
        if (peso < 0.01 || peso > 50.0)
            throw new IllegalArgumentException("Peso inválido. Debe estar entre 0.01 y 50 kg.");
        this.peso = peso;
    }

    public void setLargo(double largo) {
        if (largo < 1 || largo > 200)
            throw new IllegalArgumentException("Largo inválido.");
        this.largo = largo;
    }

    public void setAncho(double ancho) {
        if (ancho < 1 || ancho > 200)
            throw new IllegalArgumentException("Ancho inválido.");
        this.ancho = ancho;
    }

    public void setAlto(double alto) {
        if (alto < 1 || alto > 200)
            throw new IllegalArgumentException("Alto inválido.");
        this.alto = alto;
    }

    public void setContenido(String contenido) {
        if (contenido == null || contenido.trim().isEmpty())
            throw new IllegalArgumentException("Contenido no puede estar vacío.");
        this.contenido = contenido;
    }

    // Mtodo final: volumen en litros
    public final double volumenLitros() {
        return (largo * ancho * alto) / 1000.0;
    }

    // Metodo protegido: recargo volumétrico
    protected double recargoVolumetrico() {
        return volumenLitros() > 100.0 ? 5.0 : 0.0;
    }

    // Metodo abstracto: cada subclase calcula su costo
    public abstract double calcularCosto();

    // Resumen del paquete
    public String resumen() {
        return String.format(
                "Tipo: %s\nPeso: %.2f kg\nVolumen: %.2f L\nCosto: $%.2f",
                this.getClass().getSimpleName(),
                peso,
                volumenLitros(),
                calcularCosto()
        );
    }
}
