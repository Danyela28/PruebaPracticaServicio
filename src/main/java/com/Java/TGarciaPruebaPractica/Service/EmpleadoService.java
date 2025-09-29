
package com.Java.TGarciaPruebaPractica.Service;

import com.Java.TGarciaPruebaPractica.IRepository.IREmpleado;
import com.Java.TGarciaPruebaPractica.JPA.Empleado;
import com.Java.TGarciaPruebaPractica.JPA.Result;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpleadoService {


    @Autowired
    private IREmpleado iREmpleado;
    
    public Result GetAll(){
        Result result= new Result();
            try{
                result.correct=true;
                result.object = iREmpleado.findAll();
                result.Status=200;
            
        }catch(Exception ex){
            result.correct = false;
            result.errorMesaage = ex.getLocalizedMessage();
            result.ex = ex;
            result.Status = 500;
        }
            return result;
    }
    
    public Result GetById(int IdEmpleado){
        Result result =new Result();
        try{
            result.correct = true;
            result.object = iREmpleado.findById(IdEmpleado);
            result.Status = 200;
        }catch(Exception ex){
            result.correct = false;
            result.errorMesaage = ex.getLocalizedMessage();
            result.ex = ex;
            result.Status=500;
        }
        return result;
    }
    
    public Result Delete(int IdEmpleado){
        Result result = new Result();
        try{
            result.correct = true;
            iREmpleado.deleteById(IdEmpleado);
             result.Status = 200;
            
        }catch(Exception ex){
            result.correct = false;
            result.errorMesaage = ex.getLocalizedMessage();
            result.ex = ex;
            result.Status = 500;
        }
        return result;
    }
    
    public Result UpDate(Empleado empleado){
        Result result = new Result();
        try{
            Optional<Empleado> optionalEmpleado = iREmpleado.findById(empleado.getIdEmpleado());
            
            if(optionalEmpleado.isPresent()){
                
                iREmpleado.save(empleado);
                result.correct = true;
                result.object = empleado;
                result.Status = 200;
            }else{
                result.errorMesaage ="Empleado no encontrado" ;
            }
            
        }catch(Exception ex){
            result.Status = 500;
            result.correct = true;
            result.errorMesaage = ex.getLocalizedMessage();
            result.ex = ex;
        }
        return result;
    }
    
     public Result Add(Empleado empleado){
        
        Result result = new Result();
        try{
            result.correct=true;
            result.object= iREmpleado.save(empleado);
            result.Status=200;
            
        }catch(Exception ex){
            result.ex=ex;
            result.correct=false;
            result.errorMesaage = ex.getLocalizedMessage();
            result.Status=500;
        }
        return result; 
    
     }
}
