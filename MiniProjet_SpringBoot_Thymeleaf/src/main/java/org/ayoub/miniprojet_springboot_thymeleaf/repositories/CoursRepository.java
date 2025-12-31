package org.ayoub.miniprojet_springboot_thymeleaf.repositories;

import org.ayoub.miniprojet_springboot_thymeleaf.entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoursRepository extends JpaRepository<Cours, Integer> {
}
