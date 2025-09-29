
package com.Java.TGarciaPruebaPractica.IRepository;

import com.Java.TGarciaPruebaPractica.JPA.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IREmpressa extends JpaRepository<Empresa, Integer>{
    
}
