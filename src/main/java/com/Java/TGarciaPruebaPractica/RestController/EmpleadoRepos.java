
package com.Java.TGarciaPruebaPractica.RestController;


import com.Java.TGarciaPruebaPractica.JPA.Result;
import com.Java.TGarciaPruebaPractica.JPA.Empleado;
import com.Java.TGarciaPruebaPractica.Service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/empleado")
public class EmpleadoRepos {
    
    @Autowired
private EmpleadoService empleadoService;
    
    @GetMapping
    public ResponseEntity GetAll(){
        
        Result result = empleadoService.GetAll();
        return ResponseEntity.status(result.Status).body(result);
 
    }
    @GetMapping("/{idEmpleado}")
    public ResponseEntity GetById(@PathVariable("idEmpleado")int IdEmpleado){
        
        Result result = empleadoService.GetById(IdEmpleado);
        return ResponseEntity.status(result.Status).body(result);
        
    }

    @PostMapping
    public ResponseEntity ADD(@RequestBody Empleado empleado){
        
        Result result = empleadoService.Add(empleado);
        return ResponseEntity.status(result.Status).body(result);
        
    }
    //Update @PutMapping("/{IdUsuario}")  Update(@PathVariable int IdUsuario, @RequestBody Usuario usuario
//    @PutMapping("/{IdUsuario}")
    
    @PutMapping
    public ResponseEntity<Result> UpDate(@RequestBody Empleado empleado) {
        Result result = empleadoService.UpDate(empleado);
        return ResponseEntity.status(result.Status).body(result);
    }
    
    //Delete    
    @DeleteMapping("/{IdEmpleado}")
    public ResponseEntity Delete(@PathVariable int IdEmpleado){
        
        Result result = empleadoService.Delete(IdEmpleado);
        return ResponseEntity.status(result.Status).body(result);
    }
    
    
    
  
//    @GetMapping("{username}")
//    public ResponseEntity GetByUserName(@PathVariable("username") String UserName){
//        
//        Result result = new Result();
//        result.correct = true;
//        result.object = IREmpleado.findByUserName(UserName);
//        
//        return ResponseEntity.ok(result);
//    }
//    
}
