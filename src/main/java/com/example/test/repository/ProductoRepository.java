package com.example.test.repository;

import com.example.test.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
    boolean existsByNombreIgnoreCase(String nombre);

    @Transactional
    void deleteByNombreIgnoreCase(String nombre);
}
