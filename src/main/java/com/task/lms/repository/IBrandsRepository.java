package com.task.lms.repository;

import com.task.lms.model.entity.Brands;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IBrandsRepository extends JpaRepository<Brands, UUID> {

    @Query("SELECT b FROM Brands b WHERE b.code LIKE 'krm%' ORDER BY LENGTH(b.code) DESC, b.code DESC LIMIT 1")
    Optional<Brands> findLastCode();

}
