package com.example.inm.repository;

import com.example.inm.model.BillItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BillItemRepository extends JpaRepository<BillItem, Long> {

    List<BillItem> findByBillBillDateBetween(LocalDateTime start, LocalDateTime end);

    List<BillItem> findByBillId(Long billId);

    @Query("SELECT bi FROM BillItem bi WHERE bi.bill.id = :billId")
    List<BillItem> findBillItemsByBillId(@Param("billId") Long billId);
}