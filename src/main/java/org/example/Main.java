package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("=== CREAR PAQUETES ===");

            //Paquete nacional
            System.out.println("Ingrese datos del paquete nacional:");
            System.out.print("Peso (Kg): ");
            double p1 = sc.nextDouble();
            System.out.print("Largo (cm): ");
            double l1 = sc.nextDouble();
            System.out.print("Ancho (cm): ");
            double a1 = sc.nextDouble();
            System.out.print("Alto (cm): ");
            double h1 = sc.nextDouble();
            sc.nextLine();
            System.out.print("Contenido: ");
            String c1 = sc.nextLine();
            System.out.print("Zona (COSTA, SIERRA, ORIENTE, GALAPAGOS): ");
            String z1 = sc.nextLine();

            Paquete paquete1 = new PaqueteNacional(p1, l1, a1, h1, c1, z1);

            // Paquete nacional hacia GALÁPAGOS
            Paquete paquete2 = new PaqueteNacional(10, 40, 40, 40, "TEXTILES", "GALAPAGOS");

            // Paquete internacional hacia EUROPE
            Paquete paquete3 = new PaqueteInternacional(12, 50, 30, 40, "ELECTRONICA", "EUROPE");

            System.out.println("\n=== RESÚMENES ===");
            System.out.println(paquete1.resumen());
            System.out.println(paquete2.resumen());
            System.out.println(paquete3.resumen());

            // Intentar crear un paquete internacional de 35 kg
            try {
                Paquete paqueteError = new PaqueteInternacional(35, 50, 40, 30, "DOCUMENTOS", "LATAM");
            } catch (IllegalArgumentException ex) {
                System.out.println("Error al crear paquete internacional: " + ex.getMessage());
            }

            // 5️⃣ Probar setter con valor inválido
            try {
                paquete1.setPeso(0); // inválido
            } catch (IllegalArgumentException ex) {
                System.out.println("Error al modificar peso: " + ex.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Error general: " + e.getMessage());
        }

        sc.close();
    }
}

