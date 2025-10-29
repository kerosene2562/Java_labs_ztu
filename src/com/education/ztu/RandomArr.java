package com.education.ztu;

import java.util.Random;

public class RandomArr 
{
    public int[] arr = new int[1000000];
    Random rand = new Random();

    public RandomArr()
    {
        for(int i = 0; i < this.arr.length; ++i)
        {
            this.arr[i] = rand.nextInt(10);
        }
    }
}
