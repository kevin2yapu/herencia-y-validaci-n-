/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author KEVIN
 */
public class Persona {
   
    private String cedula;
    private String nombres;
    private LocalDate fechaNacimiento; // Cambiado a LocalDate para compatibilidad con java.time

    public Persona(String cedula, String nombres, LocalDate fechaNacimiento) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    
    // Métodos solicitados
    public int calcularEdad() {
        if (this.fechaNacimiento == null) return 0;
        // Corregido: Period.between ahora recibe dos objetos de tipo LocalDate
        return Period.between(this.fechaNacimiento, LocalDate.now()).getYears();
    }

    public boolean validarCedulaEcuatoriana() {
        if (this.cedula == null || this.cedula.length() != 10) return false;
        try {
            int provincia = Integer.parseInt(this.cedula.substring(0, 2));
            if ((provincia < 1 || provincia > 24) && provincia != 30) return false;

            int tercerDigito = Character.getNumericValue(this.cedula.charAt(2));
            if (tercerDigito >= 6) return false;

            int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
            int suma = 0;

            for (int i = 0; i < 9; i++) {
                int valor = Character.getNumericValue(this.cedula.charAt(i)) * coeficientes[i];
                if (valor >= 10) valor -= 9;
                suma += valor;
            }

            int verificadorCalculado = (suma % 10 == 0) ? 0 : 10 - (suma % 10);
            int verificadorReal = Character.getNumericValue(this.cedula.charAt(9));

            return verificadorCalculado == verificadorReal;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public void mostrarNombreYApellido() {
        if (this.nombres == null || this.nombres.trim().isEmpty()) {
            System.out.println("Nombre vacío.");
            return;
        }
        String[] partes = this.nombres.trim().split("\\s+");
        if (partes.length >= 2) {
            System.out.println("Nombre: " + partes[0] + " | Apellido: " + partes[partes.length - 1]);
        } else {
            System.out.println("Nombre completo: " + nombres);
        }
    }

    public String determinarGrupoEtario() {
        int edad = calcularEdad();
        StringBuilder grupos = new StringBuilder();

        if (edad >= 0 && edad <= 5) grupos.append("Primera Infancia; ");
        if (edad >= 6 && edad <= 17) grupos.append("Niñez y Adolescencia; ");
        if (edad >= 18 && edad <= 29) grupos.append("Población Joven; ");
        if (edad >= 15 && edad <= 64) grupos.append("Población Económicamente Activa (PEA); ");
        if (edad >= 65) grupos.append("Adulto Mayor; ");

        return grupos.length() > 0 ? grupos.substring(0, grupos.length() - 2) : "No Clasificado";
    }
}