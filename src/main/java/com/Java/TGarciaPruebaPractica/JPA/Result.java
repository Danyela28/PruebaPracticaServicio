
package com.Java.TGarciaPruebaPractica.JPA;


import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;


public class Result {
    public boolean correct;
    public String errorMesaage;
    public Exception ex;
    public Object object;
    public List<Object> objects;
    @JsonIgnore
    public int Status;
    
    
}
