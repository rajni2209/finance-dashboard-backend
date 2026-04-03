package com.zorvyn.assignment.repository;

import com.zorvyn.assignment.entity.FinancialRecord;
import com.zorvyn.assignment.enums.RecordType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {

    List<FinancialRecord> findByType(RecordType type);

    List<FinancialRecord> findByCategory(String category);

    List<FinancialRecord> findByDateBetween(LocalDate start , LocalDate end);

    Page<FinancialRecord> findAll(Pageable pageable);

    List<FinancialRecord> findByTypeAndCategory(RecordType type , String category);

    List<FinancialRecord> findTop5ByOrderByDateDesc();

    @Query("SELECT FUNCTION('MONTH', f.date), SUM(f.amount) FROM FinancialRecord f GROUP BY FUNCTION('MONTH', f.date)")
    List<Object[]> getMonthlyTrends();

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



}
