
package com.Java.TGarciaPruebaPractica.IRepository;

import com.Java.TGarciaPruebaPractica.JPA.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IREmpleado extends JpaRepository<Empleado, Integer>{
    
}
