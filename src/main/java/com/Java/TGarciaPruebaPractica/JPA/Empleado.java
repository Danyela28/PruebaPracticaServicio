
package com.Java.TGarciaPruebaPractica.JPA;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.util.Date;

@Entity
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name="idempleado")
    private int IdEmpleado;
    @Column (name="nombre")
    private String Nombre;
    @Column (name="apellidopaterno")
    private String ApellidoPaterno;
    @Column (name="apellidomaterno")
    private String ApellidoMaterno;
    @Column (name="fechanacimiento")
    @JsonFormat(pattern = "dd-MM-yyyy")
    private Date FechaNacimiento;
    @Column ( name="curp")
    private String Curp;
    @Column (name= "celular")
    private String Celular;
    @Column (name="username")
    private String UserName;
    @Column (name="password")
    private String Password;
    @ManyToOne
    @JoinColumn(name="idempresa")
    public Empresa Empresa;
    @ManyToOne
    @JoinColumn(name="idpuesto")
    public Puesto puesto;
    
    public void setIdEmpleado(int IdEmpleado){
        this.IdEmpleado = IdEmpleado;
    }
    public int getIdEmpleado(){
        return IdEmpleado;
    }
    public void setNombre(String Nombre){
        this.Nombre =Nombre;
    }
    public String getNombre(){
        return Nombre;
    }
    public void setApellidoPaterno(String ApellidoPaterno){
        this.ApellidoPaterno = ApellidoPaterno;
    }
    public String getApellidoPaterno(){
        return ApellidoPaterno;
    }
    public void setApellidoMaterno(String ApellidoMaterno){
        this.ApellidoMaterno = ApellidoMaterno;
    }
    public String getApellidoMaterno(){
        return ApellidoMaterno;
    }
    public void setFechaNacimiento(Date FechaNacimiento){
        this.FechaNacimiento = FechaNacimiento;
    }
    public Date getFechaNacimiento(){
        return FechaNacimiento;
    }
    public void setCurp(String Curp){
        this.Curp = Curp;
    }
    public String getCurp(){
        return Curp;
    }
    public void setCelular(String Celular){
        this.Celular = Celular;
    }
    public String getCelular(){
        return Celular;
    }
    public void setUserName(String UserName){
        this.UserName = UserName;
    }
    public String getUserName(){
        return UserName;
    }
    public void setPassword(String Password){
        this.Password = Password;
    }
    public String getPassword(){
        return Password;
    } 
}
