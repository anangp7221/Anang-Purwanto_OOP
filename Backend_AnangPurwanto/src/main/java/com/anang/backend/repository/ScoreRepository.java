package com.anang.backend.repository;

import com.anang.backend.model.Score;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

// Anotasi repository untuk interaksi dengan database
@Repository
public interface ScoreRepository extends JpaRepository<Score, UUID> {
    // Method untuk mendapatkan list score dengan point lebih besar dari minValue
    List<Score> findByPointGreaterThan(Integer minValue);

    // Method untuk mendapatkan list score diurutkan berdasarkan createdAt descending
    List<Score> findAllByOrderByCreatedAtDesc();

    // Custom Native Query untuk mengambil top scores berdasarkan point
    @Query(value = "SELECT * FROM scores s ORDER BY s.point DESC LIMIT :limit", nativeQuery = true)
    List<Score> findTopScores(@Param("limit") Integer limit);

    void delete(Optional<Score> score);
}