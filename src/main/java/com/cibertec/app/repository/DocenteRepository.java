package com.cibertec.app.repository;

import com.cibertec.app.entity.Docente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DocenteRepository extends JpaRepository<Docente, Long> {

    @Query(value = "SELECT * FROM docentes ORDER BY id", nativeQuery = true)
    List<Docente> findAllDocentes();

    @Query(value = "SELECT * FROM docentes WHERE id = :id", nativeQuery = true)
    Optional<Docente> findDocenteById(@Param("id") Long id);

    @Modifying
    @Query(value = "DELETE FROM docentes WHERE id = :id", nativeQuery = true)
    int deleteDocenteById(@Param("id") Long id);

    boolean existsByCorreo(String correo);
}
