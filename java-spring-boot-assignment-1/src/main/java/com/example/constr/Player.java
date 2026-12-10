package com.example.constr;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Player {
    private String playerName;
    private String playerCity;
    private Integer playerAge;
    private Sports sports;


    public Player(Sports sports) {
        this.sports = sports;
    }

    public String getPlayerName() {
        return playerName;
    }

    @Value("${player.name}")
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getPlayerCity() {
        return playerCity;
    }
    @Value("${player.city}")
    public void setPlayerCity(String playerCity) {
        this.playerCity = playerCity;
    }

    public Integer getPlayerAge() {
        return playerAge;
    }
    @Value("${player.age}")
    public void setPlayerAge(Integer playerAge) {
        this.playerAge = playerAge;
    }


    @Override
    public String toString() {
        return "Player{" +
                "playerName='" + playerName + '\'' +
                ", playerCity='" + playerCity + '\'' +
                ", playerAge=" + playerAge +
                ", sports=" + sports +
                '}';
    }
}
