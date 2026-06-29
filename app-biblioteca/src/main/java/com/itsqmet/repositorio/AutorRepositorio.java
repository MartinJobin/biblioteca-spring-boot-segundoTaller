package com.itsqmet.repositorio;

import com.itsqmet.entidad.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository


public interface AutorRepositorio extends JpaRepository<Autor, Long> {

}
