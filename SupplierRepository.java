package com.example.inm.repository;

import com.example.inm.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    Optional<Supplier> findByPhone(String phone);
    List<Supplier> findByRatingGreaterThanEqual(Integer rating);
    List<Supplier> findByIsActiveTrue();
}