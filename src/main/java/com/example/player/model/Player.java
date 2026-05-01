/*
 * You can use the following import statements
 * 
 * 
 */

// Write your code here
package com.example.player.model;

import javax.persistence.*;

@Entity
@Table(name = "team")
public class Player {
    @Id
    @Column(name = "playerid")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int playerId;
    @Column(name = "playername")
    private String playerName;
    @Column(name = "jerseynumber")
    private Integer jerseyNumber;
    @Column(name = "role")
    private String role;

    public Player() {
    }

    public Player(int playerId, String playerName, Integer jerseyNumber, String role) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.jerseyNumber = jerseyNumber;
        this.role = role;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setJerseyNumber(Integer jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
    }

    public Integer getJerseyNumber() {
        return jerseyNumber;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}
