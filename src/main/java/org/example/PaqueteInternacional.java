package org.example;

/*
 * Author: Erick Sanguña, Jonathan Pardo
 * Fecha: 23/10/2025
 * Descripción:
 */

public class PaqueteInternacional extends Paquete {
    private String region;

    public PaqueteInternacional(double peso, double largo, double ancho, double alto, String contenido, String region) {
        super(peso, largo, ancho, alto, contenido);
        if (peso > 30.0)
            throw new IllegalArgumentException("Peso máximo para envíos internacionales: 30 kg.");
        if (!region.equals("LATAM") && !region.equals("NORTH_AMERICA") && !region.equals("EUROPE") &&
                !region.equals("ASIA") && !region.equals("AFRICA") && !region.equals("OCEANIA"))
            throw new IllegalArgumentException("Región inválida.");
        this.region = region;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        if (!region.equals("LATAM") && !region.equals("NORTH_AMERICA") && !region.equals("EUROPE") &&
                !region.equals("ASIA") && !region.equals("AFRICA") && !region.equals("OCEANIA"))
            throw new IllegalArgumentException("Región inválida.");
        this.region = region;
    }

    @Override
    public double calcularCosto() {
        double costo = 10.0 + (2.5 * getPeso());

        // Arancel según contenido
        switch (getContenido().toUpperCase()) {
            case "DOCUMENTOS": costo += 0; break;
            case "ELECTRONICA": costo += 8; break;
            case "TEXTILES": costo += 4; break;
            default: costo += 6; break;
        }

        // Recargo por región
        switch (region) {
            case "LATAM": costo += 5; break;
            case "EUROPE":
            case "NORTH_AMERICA": costo += 8; break;
            case "ASIA":
            case "AFRICA":
            case "OCEANIA": costo += 12; break;
        }

        costo += recargoVolumetrico();
        return costo;
    }
}
