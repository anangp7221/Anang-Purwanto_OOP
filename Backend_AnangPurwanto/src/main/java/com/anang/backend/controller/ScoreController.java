package com.anang.backend.controller;

import com.anang.backend.model.Score;
import com.anang.backend.service.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

// Anotasi REST API Controller dan Request Mapping
@RestController
@RequestMapping("/api/scores")
@CrossOrigin(origins = "*")
public class ScoreController {

    // Dependency Injection dari ScoreService
    @Autowired
    private ScoreService scoreService;

    // GET /api/scores/{scoreId}
    @GetMapping("/{scoreId}")
    public ResponseEntity<?> getScoreById(@PathVariable("scoreId") UUID scoreId) {
        Optional<Score> score = scoreService.getScoreById(scoreId);

        if (score.isPresent()) {
            return ResponseEntity.ok(score.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Score not found with ID: " + scoreId);
        }
    }

    @GetMapping
    // TODO:
    // 1. Beri anotasi yang sesuai untuk endpoint GET beserta endpoint yang sesuai
    public ResponseEntity<List<Score>> getAllScores() {
        // 2. Gunakan scoreService untuk memanggil getAllScores() dan simpan scores tersebut ke suatu variabel menggunakan List
        List<Score> scores = scoreService.getAllScores();
        // 3. Kembalikan variabel berisi scores tersebut
        return ResponseEntity.ok(scores);
    }

    @GetMapping("/leaderboard")
    // TODO:
    // 1. Beri anotasi yang sesuai untuk endpoint GET beserta endpoint yang sesuai
    public  ResponseEntity<List<Score>> getLeaderboardByPoint(
            @RequestParam(defaultValue = "10") Integer limit
	/* 2. tambahkan parameter'@RequestParam' dengan defaultValue 10
	   3. serta Integer limit */){
        List<Score> scores = scoreService.getLeaderboard(limit);
        // 4. Gunakan scoreService untuk memanggil getLeaderboard() dengan parameter yang sesuai
        //    dan simpan scores tersebut ke suatu variabel menggunakan List
        // 5. Kembalikan variabel berisi scores tersebut
        return ResponseEntity.ok(scores);
    }

    @GetMapping("/above/{minValue}")
    // TODO:
    // 1. Beri anotasi yang sesuai untuk endpoint GET beserta endpoint yang sesuai
    public ResponseEntity<List<Score>> getScoresAboveValue(
            @PathVariable Integer minValue
            /* 2. tambahkan '@PathVariable' untuk Integer minValue*/){
        // 3. Gunakan scoreService untuk memanggil getScoreAboveValue() dengan parameter yang sesuai
        //    dan simpan scores tersebut ke suatu variabel menggunakan List
        List<Score> scores = scoreService.getScoreAboveValue(minValue);
        // 4. Kembalikan variabel berisi scores tersebut
        return ResponseEntity.ok(scores);
    }

    @GetMapping("/scores/recent")
    // TODO:
    // 1. Beri anotasi yang sesuai untuk endpoint GET beserta endpoint yang sesuai
    public ResponseEntity<List<Score>> getRecentScores(){
        // 2. Gunakan scoreService untuk memanggil getRecentScores() dengan parameter yang sesuai
        //    dan simpan scores tersebut ke suatu variabel menggunakan List
        List<Score> scores = scoreService.getRecentScores();
        // 3. Kembalikan variabel berisi scores tersebut
        return ResponseEntity.ok(scores);
    }

    @DeleteMapping("scores/{scoreId}")
    // TODO:
    // 1. Beri anotasi yang sesuai untuk endpoint DELETE beserta endpoint yang sesuai
    public  ResponseEntity<?> deleteScore(
            @PathVariable UUID scoreId
            /* 2. tambahkan '@PathVariable' untuk scoreId*/){
        // 3. buat try-catch block
        try {
            scoreService.deleteScore(scoreId);
            return ResponseEntity.ok(Map.of("message", "score dengan id" + scoreId + "berhasil dihapus"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of());
        }
        // pada try block:
        //  gunakan scoreService untuk memanggil deleteScore() dengan parameter yang sesuai
        //  kembalikan respons untuk menandakan score berhasil dihapus
        // pada catch block:
        //  kembalikan response error dengan status NOT_FOUND beserta body error yang sesuai

    }


    // POST /api/scores
    @PostMapping
    public ResponseEntity<?> createScore(@RequestBody Score score) {
        try {
            Score createdScore = scoreService.createScore(score);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdScore);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Failed to create score: " + e.getMessage());
        }
    }
}