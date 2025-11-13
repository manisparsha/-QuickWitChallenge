package com.stupidfast.game.service;

import com.stupidfast.game.model.Player;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PlayerService {
    
    private Map<String, Player> players;
    
    public PlayerService() {
        this.players = new ConcurrentHashMap<>();
    }
    
    public Player createOrGetPlayer(String playerId, String playerName) {
        if (!players.containsKey(playerId)) {
            Player player = new Player(playerId, playerName != null ? playerName : "Anonymous");
            players.put(playerId, player);
        }
        return players.get(playerId);
    }
    
    public Player getPlayer(String playerId) {
        return players.get(playerId);
    }
    
    public void updatePlayerScore(String playerId, int points) {
        Player player = players.get(playerId);
        if (player != null) {
            player.incrementScore(points);
        }
    }
    
    public void resetPlayerScore(String playerId) {
        Player player = players.get(playerId);
        if (player != null) {
            player.setScore(0);
        }
    }
}