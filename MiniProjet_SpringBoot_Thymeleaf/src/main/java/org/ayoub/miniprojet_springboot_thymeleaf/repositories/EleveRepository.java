package org.ayoub.miniprojet_springboot_thymeleaf.repositories;

import org.ayoub.miniprojet_springboot_thymeleaf.entities.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EleveRepository extends JpaRepository<Eleve, Integer> {
}
