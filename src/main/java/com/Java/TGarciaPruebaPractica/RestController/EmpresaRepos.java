
package com.Java.TGarciaPruebaPractica.RestController;

import com.Java.TGarciaPruebaPractica.JPA.Result;
import com.Java.TGarciaPruebaPractica.Service.EmpresaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/Empresa")
public class EmpresaRepos {
    
    @Autowired
    private EmpresaService empresaService;
    
    @GetMapping
    public ResponseEntity GetAll(){
        
        Result result = empresaService.GetAll();
        return ResponseEntity.status(result.Status).body(result);
 
    }
    
}
