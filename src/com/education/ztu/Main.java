package com.education.ztu;

import com.education.ztu.game.Student;
import com.education.ztu.game.Team;

public class Main {

    public static void main(String[] args) {
        Student stud1 = new Student("Vadim", 20);
        Student clone = stud1;

        System.out.println("stud1 == clone: " + (stud1 == clone));
        System.out.println("stud1.equals(clone): " + stud1.equals(clone));

        System.out.println("stud1.hashCode(): " + stud1.hashCode());
        System.out.println("clone.hashCode(): " + clone.hashCode());

        System.out.println("\nstud1.toString(): " + stud1.toString());
        System.out.println("clone.toString(): " + clone.toString());

        System.out.println("\nStudent info after clone changes:");
        clone.setName("newName");
        clone.setAge(999);

        System.out.println("stud1.toString(): " + stud1.toString());
        System.out.println("clone.toString(): " + clone.toString());

        Team<Student> team1 = new Team<>("FIKT");
        team1.addNewParticipant(stud1);
        team1.addNewParticipant(new Student("Sasha", 21));

        Team<Student> cloneTeam = team1.clone();
        System.out.println("\nName of original team " + team1.getName());
        System.out.println("Name of clone team " + cloneTeam.getName());

        System.out.println("\nNames of teams after copy team rename:");
        cloneTeam.setName("newTeamName");
        cloneTeam.getParticipants().get(0).setAge(100);

        System.out.println("Name of original team " + team1.getParticipants());
        System.out.println("Name of clone team " + cloneTeam.getParticipants());
    }
}
