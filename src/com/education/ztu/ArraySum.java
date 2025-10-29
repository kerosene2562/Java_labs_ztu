package com.education.ztu;

public class ArraySum 
{
    private int[] arr;

    public ArraySum(int[] arr)
    {
        this.arr = arr;
    }

    public void printSum()
    {
        double end;
        double start = System.currentTimeMillis();
        int sum = 0;
        for (int i : arr) {
            sum += i;
        }
        end = System.currentTimeMillis();
        System.out.println("sum: " + sum + "\ntime: " + (end - start) + "ms");
    }
}
