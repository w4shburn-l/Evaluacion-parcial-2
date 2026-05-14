package com.example.techstore_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.techstore_api.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>{

}
