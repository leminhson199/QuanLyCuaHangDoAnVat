package com.example.demo.repository;

import com.example.demo.model.Invoice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    Page<Invoice> findByTenNguoiDungContainingIgnoreCase(String keyword, Pageable pageable);

    @Query("SELECT i FROM Invoice i " +
            "WHERE i.ngayTao >= :startDate AND i.ngayTao <= :endDate " +
            "ORDER BY i.ngayTao DESC")
    Page<Invoice> findByNgayTaoBetween(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            Pageable pageable);

    Page<Invoice> findByTenNguoiDungContainingIgnoreCaseAndNgayTaoBetween(
            String keyword, LocalDateTime start, LocalDateTime end, Pageable pageable);

    Page<Invoice> findByTongTien(Double tongTien, Pageable pageable);

    Page<Invoice> findByTenNguoiDungContainingIgnoreCaseAndTongTien(String tenNguoiDung, Double tongTien, Pageable pageable);

    Page<Invoice> findByTongTienAndNgayTaoBetween(
            Double tongTien, LocalDateTime start, LocalDateTime end, Pageable pageable);

    Page<Invoice> findByTenNguoiDungContainingIgnoreCaseAndTongTienAndNgayTaoBetween(
            String tenNguoiDung, Double tongTien, LocalDateTime start, LocalDateTime end, Pageable pageable);

    Page<Invoice> findByTongTienBetween(Double min, Double max, Pageable pageable);

    Page<Invoice> findByTenNguoiDungContainingIgnoreCaseAndTongTienBetween(
            String tenNguoiDung, Double min, Double max, Pageable pageable);

    Page<Invoice> findByTongTienBetweenAndNgayTaoBetween(
            Double min, Double max, LocalDateTime start, LocalDateTime end, Pageable pageable);

    Page<Invoice> findByTenNguoiDungContainingIgnoreCaseAndTongTienBetweenAndNgayTaoBetween(
            String tenNguoiDung, Double min, Double max, LocalDateTime start, LocalDateTime end, Pageable pageable);

}


