package com.tp.soap_jaxws_spring.repositories;


import com.tp.soap_jaxws_spring.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {
}