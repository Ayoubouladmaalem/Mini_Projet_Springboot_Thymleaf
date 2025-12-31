package org.ayoub.miniprojet_springboot_thymeleaf.repositories;

import org.ayoub.miniprojet_springboot_thymeleaf.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FiliereRepository extends JpaRepository<Filiere, Integer> {
}
