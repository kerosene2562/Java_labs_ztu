package com.education.ztu.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Team <T extends Participant>{
    private String name;
    private List<T> participants = new ArrayList<>();

    public Team(String name) {
        this.name = name;
    }
    public void addNewParticipant(T participant) {        
        if(participant instanceof Participant) {
            System.out.println("To the team " + name + " was added participant " + ((Participant) participant).getName());
            this.participants.add(participant);
        } else {
            System.out.println("To the team " + name + " was added participant " + participant);
            this.participants.add(participant);
        }
    }
    public void playWith(Team <T> team) {
        String winnerName;
        Random random = new Random();
        int i = random.nextInt(2);
        if(i == 0) {
            winnerName = this.name;
        } else {
            winnerName = team.name;
        }
        System.out.println("The team " + winnerName + " is winner!");
    }

    public String getName() {
        return name;
    }

    public List<T> getParticipants() {
        return participants;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setParticipants(List<T> participants) {
        this.participants = participants;
    }

    public Team<T> clone(){
        Team<T> clone = new Team<>(this.getName());
        for (T participant : this.participants) {
            try {
                T parClone = (T) participant.clone();
                clone.addNewParticipant(parClone);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
        return clone;
    }
}
