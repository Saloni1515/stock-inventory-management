package com.example.inm.repository;

import com.example.inm.model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {

    List<Bill> findAllByOrderByBillDateDesc();

    List<Bill> findByBillDateAfter(LocalDateTime date);

    List<Bill> findByBillDateBetween(LocalDateTime start, LocalDateTime end);

    // Fix: Use proper query method names
    List<Bill> findByBillDateGreaterThanEqual(LocalDateTime date);

    @Query("SELECT COALESCE(SUM(b.finalAmount), 0) FROM Bill b WHERE b.billDate BETWEEN :start AND :end")
    Double getTotalSalesBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

    @Query("SELECT COALESCE(AVG(b.finalAmount), 0) FROM Bill b")
    Double findAverageOrderValue();
}