
package com.Java.TGarciaPruebaPractica.JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Empresa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idempresa")
    private int IdEmpresa;
    @Column(name="nombree")
    private String NombreE;
    
    public void setIdEmpresa(int IdEmpresa){
        this.IdEmpresa = IdEmpresa;
    }
    public int getIdEmpresa(){
        return IdEmpresa;
    }
    public void setNombreE(String NombreE){
        this.NombreE = NombreE;
    }
    public String getNombreE(){
        return NombreE;
    }
}
