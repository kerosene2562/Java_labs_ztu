package com.education.ztu;

import java.util.Collections;
import java.util.Comparator;

import com.education.ztu.game.MyComparator;
import com.education.ztu.game.Participant;
import com.education.ztu.game.Student;
import com.education.ztu.game.Team;

public class Main2 {
    public static void main(String[] args) {

        Student stud1 = new Student("Vadim", 22);
        Student stud2 = new Student("Sasha", 21);
        Student stud3 = new Student("Yaroslav", 20);
        Team<Student> team = new Team<>("FIKT");
        team.addNewParticipant(stud1);
        team.addNewParticipant(stud2);
        team.addNewParticipant(stud3);

        MyComparator ageCompare = new MyComparator();

        System.out.println("Sorting by compareTo with name:");
        Collections.sort(team.getParticipants());

        for(int i = 0; i < team.getParticipants().size(); i++)
        {
            System.out.println(team.getParticipants().get(i));
        }

        System.out.println("After sorting with age (Comparator):");
        Collections.sort(team.getParticipants(), ageCompare);

        for(int i = 0; i < team.getParticipants().size(); i++)
        {
            System.out.println(team.getParticipants().get(i));
        }

        System.out.println("After sorting with name and then with age (Comparator):");

        Comparator<Participant> comparing = Comparator.comparing(Participant::getName).thenComparing(Participant::getAge);
        Collections.sort(team.getParticipants(), comparing);

        for(int i = 0; i < team.getParticipants().size(); i++)
        {
            System.out.println(team.getParticipants().get(i));
        }
    }
}
