
package com.Java.TGarciaPruebaPractica.Service;

import com.Java.TGarciaPruebaPractica.IRepository.IREmpressa;
import com.Java.TGarciaPruebaPractica.JPA.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpresaService {
    
      @Autowired
    private IREmpressa iREmpresa;
    
    
     public Result GetAll(){
        Result result = new Result();
        try{
            result.correct = true;
            result.object = iREmpresa.findAll();
            result.Status=200;
            
        }catch(Exception ex){          
            result.ex = ex;
            result.errorMesaage=ex.getLocalizedMessage();
            result.correct = false;
            result.Status=500;
        }
        return result;
    }
    
}
