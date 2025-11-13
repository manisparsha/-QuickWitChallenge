package com.stupidfast.game.controller;

import com.stupidfast.game.model.AnswerSubmission;
import com.stupidfast.game.model.GameResponse;
import com.stupidfast.game.service.GameService;
import com.stupidfast.game.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class GameController {
    
    @Autowired
    private GameService gameService;
    
    @Autowired
    private PlayerService playerService;
    
    @PostMapping("/answer")
    public ResponseEntity<GameResponse> submitAnswer(@RequestBody AnswerSubmission submission) {
        // Validate submission
        if (submission.getQuestionId() == null || submission.getPlayerId() == null) {
            return ResponseEntity.badRequest().body(
                new GameResponse(false, "Missing required fields", null)
            );
        }
        
        int points = gameService.processAnswer(submission);
        
        String message;
        if (points > 0) {
            message = "Great! You answered incorrectly and got " + points + " points!";
        } else if (points == 0) {
            message = "Hmm, something went wrong.";
        } else {
            if (points == -1) {
                message = "Oops, you were too slow! Penalty of 1 point.";
            } else {
                message = "You answered correctly! That's not what we wanted. Penalty of 2 points.";
            }
        }
        
        return ResponseEntity.ok(new GameResponse(true, message, points));
    }
    
    @GetMapping("/score/{playerId}")
    public ResponseEntity<GameResponse> getScore(@PathVariable String playerId) {
        var player = playerService.getPlayer(playerId);
        if (player == null) {
            return ResponseEntity.ok(new GameResponse(false, "Player not found", null));
        }
        
        return ResponseEntity.ok(new GameResponse(true, "Score retrieved", player.getScore()));
    }
    
    @PostMapping("/start")
    public ResponseEntity<GameResponse> startGame(@RequestParam(required = false) String playerId,
                                                 @RequestParam(required = false) String playerName) {
        if (playerId == null || playerId.isEmpty()) {
            return ResponseEntity.badRequest().body(
                new GameResponse(false, "Player ID is required", null)
            );
        }
        
        var player = playerService.createOrGetPlayer(playerId, playerName);
        
        return ResponseEntity.ok(new GameResponse(true, "Game started", player));
    }
}