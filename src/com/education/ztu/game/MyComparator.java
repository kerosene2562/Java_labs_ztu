package com.education.ztu.game;

import java.util.Comparator;

public class MyComparator implements Comparator<Participant> {
    @Override
    public int compare(Participant par1, Participant par2)
    {
        return Integer.compare(par1.getAge(), par2.getAge());
    }
}
