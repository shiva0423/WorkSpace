package com.example.constr;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Sports {
    private String sportName;
    private String sportType;
    private Integer playerCount;
    private Accessories accessories;



    public Sports(Accessories accessories) {
        this.accessories = accessories;
    }


    public String getSportName() {
        return sportName;
    }

    @Value("${sports.name}")
    public void setSportName(String sportName) {
        this.sportName = sportName;
    }

    public String getSportType() {
        return sportType;
    }
    @Value("${sports.type}")
    public void setSportType(String sportType) {
        this.sportType = sportType;
    }

    public Integer getPlayerCount() {
        return playerCount;
    }
    @Value("${sports.count}")
    public void setPlayerCount(Integer playerCount) {
        this.playerCount = playerCount;
    }

    @Override
    public String toString() {
        return "Sports{" +
                "sportName='" + sportName + '\'' +
                ", sportType='" + sportType + '\'' +
                ", playerCount=" + playerCount +
                ", accessories=" + accessories +
                '}';
    }
}
