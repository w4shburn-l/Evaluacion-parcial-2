package com.example.techstore_api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.techstore_api.dto.ProductoDTO;
import com.example.techstore_api.model.Producto;
import com.example.techstore_api.repository.ProductoRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repository;

    public List<Producto> listarTodos() {
        return repository.findAll();
    }

    public Producto crear(ProductoDTO dto) {
        Producto p = new Producto();
        p.setNombre(dto.getNombre());
        p.setDescripcion(dto.getDescripcion());
        p.setPrecio(dto.getPrecio());
        p.setStock(dto.getStock());
        p.setCategoria(dto.getCategoria());
        p.setActivo(dto.getActivo() != null ? dto.getActivo() : true);
        return repository.save(p);
    }

    public Producto modificar(Long id, ProductoDTO dto) {
        Producto p = repository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        p.setNombre(dto.getNombre());
        p.setDescripcion(dto.getDescripcion());
        p.setPrecio(dto.getPrecio());
        p.setStock(dto.getStock());
        p.setCategoria(dto.getCategoria());
        p.setActivo(dto.getActivo());
        return repository.save(p);
    }

    public void eliminar(Long id) {
        Producto p = repository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        p.setActivo(false);
        repository.save(p);

    }

}
