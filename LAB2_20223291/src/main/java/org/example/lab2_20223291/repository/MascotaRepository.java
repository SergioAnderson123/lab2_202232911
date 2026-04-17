package org.example.lab2_20223291.repository;

import jakarta.transaction.Transactional;
import org.example.lab2_20223291.entity.mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MascotaRepository extends JpaRepository<mascota,Integer> {


    List<mascota> findbymascota (String textoIngresado);

    @Query(nativeQuery = true , value = "SELECT * FROM clinica_veterinaria.mascota where nombre = ?1)")
    List<mascota> buscarporMascota (String textoMascota);


    //para insertar/actualizar/borrar -> agregamos @Transactional y @Modifying
    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE clinica_veterinaria.mascota SET nombre = ?1 WHERE id = ?2")
    void actualizarnombremascota(String nombre, int id);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE clinica_veterinaria.mascota SET especie = ?1 WHERE id = ?2")
    void actualizarespeciemascota(String especie, int id);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE clinica_veterinaria.mascota SET raza = ?1 WHERE id = ?2")
    void actualizarrazamascota(String raza, int id);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE clinica_veterinaria.mascota SET edad = ?1 WHERE id = ?2")
    void actualizaredadmascota(int edad, int id);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE clinica_veterinaria.mascota SET nombre_dueno = ?1 WHERE id = ?2")
    void actualizarnombre_dueno_mascota(String dueno_mascota, int id);

    // Para borrar:














}
