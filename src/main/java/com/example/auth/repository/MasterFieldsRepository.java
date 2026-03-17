package com.example.auth.repository;

import com.example.auth.entity.MasterFields;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MasterFieldsRepository extends JpaRepository<MasterFields, String> {
}
