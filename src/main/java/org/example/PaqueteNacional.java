package org.example;

// Clase PaqueteNacional que hereda de Paquete
public class PaqueteNacional extends Paquete {

    // Atributo privado que indica la zona de envío
    private String zona;

    // Constructor de la clase
    public PaqueteNacional(double peso, double largo, double ancho, double alto, String contenido, String zona) {
        // Llamada al constructor de la clase base Paquete para inicializar los atributos heredados
        super(peso, largo, ancho, alto, contenido);

        // Validación de la zona: solo se aceptan COSTA, SIERRA, ORIENTE, GALAPAGOS
        if (!zona.equals("COSTA") && !zona.equals("SIERRA") && !zona.equals("ORIENTE") && !zona.equals("GALAPAGOS"))
            throw new IllegalArgumentException("Zona inválida.");

        // Asignación del valor al atributo zona
        this.zona = zona;
    }

    // Getter para obtener la zona del paquete
    public String getZona() {
        return zona;
    }

    // Setter para modificar la zona del paquete
    public void setZona(String zona) {
        // Validación de la zona al modificarla
        if (!zona.equals("COSTA") && !zona.equals("SIERRA") && !zona.equals("ORIENTE") && !zona.equals("GALAPAGOS"))
            throw new IllegalArgumentException("Zona inválida.");

        // Asignación del valor al atributo
        this.zona = zona;
    }

    // Metodo que calcula el costo total del paquete
    @Override
    public double calcularCosto() {
        // Tarifa base: 3.0 + 1.2 USD por cada kg de peso
        double costo = 3.0 + (1.2 * getPeso());

        // Recargo adicional según la zona
        switch (zona) {
            case "ORIENTE": costo += 2.0; break;      // Recargo 2 USD para ORIENTE
            case "GALAPAGOS": costo += 6.0; break;    // Recargo 6 USD para GALÁPAGOS
            // COSTA y SIERRA no tienen recargo
        }

        // Se suma el recargo volumétrico definido en la clase base
        costo += recargoVolumetrico();

        // Retorna el costo total
        return costo;
    }
}
