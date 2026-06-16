/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author KEVIN
 */
public class Main {
    public static void main(String[] args) {
        // Listas para almacenar 100 objetos de cada clase
        List<Conductor> conductores = new ArrayList<>();
        List<Pasajero> pasajeros = new ArrayList<>();
        List<Vehiculo> vehiculos = new ArrayList<>();
        List<Viaje> viajes = new ArrayList<>();

        // Ciclo repetitivo para instanciar 100 objetos por cada clase
        for (int i = 1; i <= 100; i++) {
            String cedulaValida = generarCedulaEcuatorianaValida(i);
            
            // Variación de años para cubrir todos los grupos etarios
            int anioNacimiento = 2026 - (i % 80); 
            LocalDate fechaNac = LocalDate.of(anioNacimiento, 5, 10);

            // 1. Instanciando la Jerarquía de forma correcta
            // Conductor recibe 4 parámetros
            conductores.add(new Conductor(cedulaValida, "ConductorNombre" + i + " Apellido" + i, fechaNac, "Tipo E"));
            
            // Pasajero recibe los datos adaptados exactamente a tu molde
            pasajeros.add(new Pasajero("VIP", "Efectivo", cedulaValida, "PasajeroNombre" + i + " Apellido" + i, fechaNac));

            // 2. Instanciando las Clases Tradicionales
            vehiculos.add(new Vehiculo("PBA-" + (1000 + i), "Chevrolet", "Sail " + i));
            viajes.add(new Viaje("VJR-" + i, "Sector Centro " + i, "Sector Norte " + i, 3.50 + (i * 0.1)));
        }

        // Verificación del tamaño de las colecciones creadas
        System.out.println("--- OBJETOS CREADOS EXITOSAMENTE ---");
        System.out.println("Conductores en la lista: " + conductores.size());
        System.out.println("Pasajeros en la lista: " + pasajeros.size());
        System.out.println("Vehículos en la lista: " + vehiculos.size());
        System.out.println("Viajes en la lista: " + viajes.size());
        System.out.println("-------------------------------------\n");

        // 4. Demostración de los métodos requeridos usando objetos de la lista
        System.out.println("--- PRUEBA DE FUNCIONALIDADES (Muestra de 3 casos) ---");
        int[] indicesDePrueba = {5, 25, 75}; 

        for (int index : indicesDePrueba) {
            Conductor cond = conductores.get(index);
            System.out.println("Evaluando Objeto Nro: " + index);
            System.out.println("Cédula evaluada: " + cond.getCedula());
            System.out.println("¿Es Cédula Ecuatoriana Válida?: " + cond.validarCedulaEcuatoriana());
            
            // Mostrar nombre y apellido separados
            cond.mostrarNombreYApellido();
            
            System.out.println("Edad Calculada: " + cond.calcularEdad() + " años");
            System.out.println("Grupo Etario Asignado: " + cond.determinarGrupoEtario());
            System.out.println("-------------------------------------");
        }
    }

    // Helper Algorítmico para generar Cédulas Reales Ecuatorianas válidas en el bucle
    private static String generarCedulaEcuatorianaValida(int secuencia) {
        String provincia = String.format("%02d", (secuencia % 24) + 1);
        String tercerDigito = "2"; 
        String consecutivos = String.format("%06d", secuencia);
        String base = provincia + tercerDigito + consecutivos;

        int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        int suma = 0;
        for (int i = 0; i < 9; i++) {
            int valor = Character.getNumericValue(base.charAt(i)) * coeficientes[i];
            if (valor >= 10) valor -= 9;
            suma += valor;
        }
        int verificador = (suma % 10 == 0) ? 0 : 10 - (suma % 10);
        return base + verificador;
    }
}