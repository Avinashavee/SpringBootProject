package com.example.auth.repository;

import com.example.auth.entity.KjpdfAnnotation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KjpdfAnnotationRepository extends JpaRepository<KjpdfAnnotation, String> {
}
