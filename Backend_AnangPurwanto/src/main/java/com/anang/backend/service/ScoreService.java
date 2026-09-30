package com.anang.backend.service;

import com.anang.backend.model.Score;
import com.anang.backend.repository.ScoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

// Anotasi agar Spring mengenali class ini sebagai service layer
@Service
public class ScoreService {
    // Dependency Injection dari ScoreRepository
    @Autowired
    private ScoreRepository scoreRepository;

    // Method untuk membuat score baru
    public Score createScore(Score score) {
        return scoreRepository.save(score);
    }

    // Method untuk mengembalikan score berdasarkan scoreId
    public Optional<Score> getScoreById(UUID scoreId) {
        return scoreRepository.findById(scoreId);
    }
}