package com.kyron.repository;

import com.kyron.entity.Icd10Code;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface Icd10Repository extends JpaRepository<Icd10Code, Long> {

    @Query("""
        SELECT i
        FROM Icd10Code i
        WHERE LOWER(i.description) LIKE LOWER(CONCAT('%', :search, '%'))
           OR LOWER(i.code) LIKE LOWER(CONCAT('%', :search, '%'))
        ORDER BY i.code
        """)
    List<Icd10Code> search(@Param("search") String search);
}