package com.emre.projeyonetimsistemi.repository;

import com.emre.projeyonetimsistemi.model.Proje;
import org.springframework.data.jpa.repository.JpaRepository; // Bu import şart!
import org.springframework.stereotype.Repository;

@Repository
public interface ProjeRepository extends JpaRepository<Proje, Long> {
    // extends JpaRepository yazmazsak save, findAll, findById metodları gelmez!
}