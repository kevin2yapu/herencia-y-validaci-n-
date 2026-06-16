/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.time.LocalDate;


/**
 *
 * @author KEVIN
 */

public class Conductor extends Persona {
    private String tipoLicencia;
   

    public Conductor(String cedula, String nombres, LocalDate fechaNacimiento, String tipoLicencia) {
        super(cedula, nombres, fechaNacimiento);
        this.tipoLicencia = tipoLicencia;
       
    }

   
    

    public String getTipoLicencia() {
        return tipoLicencia;
    }

    public void setTipoLicencia(String tipoLicencia) {
        this.tipoLicencia = tipoLicencia;
    }
    
    
    
}
    
    
    

