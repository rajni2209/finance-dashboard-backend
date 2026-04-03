package com.zorvyn.finance.management.repository;

import com.zorvyn.finance.management.entity.FinancialRecord;
import com.zorvyn.finance.management.enums.RecordType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {


    Page<FinancialRecord> findAll(Pageable pageable);


    List<FinancialRecord> findTop5ByOrderByDateDesc();


    @Query("SELECT COALESCE(SUM(f.amount),0) FROM FinancialRecord f WHERE f.type = :type")
    Double getTotalByType(@Param("type") RecordType type);

    @Query("""
    SELECT f.category,
           SUM(CASE WHEN f.type = 'INCOME' THEN f.amount ELSE 0 END),
           SUM(CASE WHEN f.type = 'EXPENSE' THEN f.amount ELSE 0 END)
    FROM FinancialRecord f
    GROUP BY f.category
    """)
    List<Object[]> getCategorySummary();

    @Query("""
    SELECT FUNCTION('MONTH', f.date),
           SUM(CASE WHEN f.type = 'INCOME' THEN f.amount ELSE 0 END),
           SUM(CASE WHEN f.type = 'EXPENSE' THEN f.amount ELSE 0 END)
    FROM FinancialRecord f
    GROUP BY FUNCTION('MONTH', f.date)
    """)
    List<Object[]> getMonthlyIncomeExpense();

    @Query("""
    SELECT f FROM FinancialRecord f
    WHERE (:type IS NULL OR f.type = :type)
    AND (:category IS NULL OR f.category = :category)
    AND (:startDate IS NULL OR f.date >= :startDate)
    AND (:endDate IS NULL OR f.date <= :endDate)
    """)
    List<FinancialRecord> findWithFilters(
            @Param("type") RecordType type,
            @Param("category") String category,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );


}
