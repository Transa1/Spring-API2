package com.formaciondbi.springboot.app.productos.model.dao;

import org.springframework.data.repository.CrudRepository;
import com.formaciondbi.springboot.app.productos.model.Producto;

public interface ProductoDao extends CrudRepository<Producto, Long> {
	
}
