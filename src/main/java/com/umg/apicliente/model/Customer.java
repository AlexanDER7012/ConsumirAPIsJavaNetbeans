
package com.umg.apicliente.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true )
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
  private int id;
    private String nombre;
    private String apellido;
    private String direccion;
    private String correo;
    private String telefono;
    private String ingreso;
    private boolean status;
  
}
