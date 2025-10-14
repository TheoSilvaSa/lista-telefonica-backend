package com.listatelefonica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.listatelefonica.model.Contato;

@Repository
public interface ContatoRepository extends JpaRepository<Contato, Long> {
}
