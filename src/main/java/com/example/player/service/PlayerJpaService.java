/*
 * You can use the following import statements
 * 
 * import org.springframework.beans.factory.annotation.Autowired;
 * import org.springframework.http.HttpStatus;
 * import org.springframework.stereotype.Service;
 * import org.springframework.web.server.ResponseStatusException;
 * import java.util.*;
 * 
 */

package com.example.player.service;

import com.example.player.model.Player;
import com.example.player.repository.*;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PlayerJpaService implements PlayerRepository {
    @Autowired
    private PlayerJpaRepository playerJpaRepository;

    @Override
    public List<Player> getAllPlayers() {
        List<Player> player = playerJpaRepository.findAll();
        return player;
    }

    @Override
    public Player addPlayer(Player player) {
        playerJpaRepository.save(player);
        return player;

    }

    @Override
    public Player getPlayerById(int playerId) {
        try {
            Player player = playerJpaRepository.findById(playerId).get();
            return player;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public Player updatePlayer(int playerId, Player player) {
        try {
            Player toUpdate = playerJpaRepository.findById(playerId).get();
            if (player.getPlayerName() != null) {
                toUpdate.setPlayerName(player.getPlayerName());
            }
            if (player.getJerseyNumber() != null) {
                toUpdate.setJerseyNumber(player.getJerseyNumber());
            }
            if (player.getRole() != null) {
                toUpdate.setRole(player.getRole());
            }

            playerJpaRepository.save(toUpdate);
            return toUpdate;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public void deletePlayer(int playerId) {
        try {
            playerJpaRepository.deleteById(playerId);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}