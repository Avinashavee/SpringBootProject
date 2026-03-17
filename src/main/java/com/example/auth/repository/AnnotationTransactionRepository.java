package com.example.auth.repository;

import com.example.auth.entity.AnnotationTransaction;
import com.example.auth.entity.KjpdfAnnotation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnnotationTransactionRepository extends JpaRepository<AnnotationTransaction, Long> {
    void deleteByAnnotation(KjpdfAnnotation annotation);
    java.util.List<AnnotationTransaction> findByAnnotation(KjpdfAnnotation annotation);
}
