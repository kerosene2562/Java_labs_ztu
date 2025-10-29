package com.education.ztu;

public class CalcThread implements Runnable
{
    public int[] arr;
    private int start;
    private int end;
    private int sum = 0;

    public CalcThread(int[] arr, int start, int end)
    {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run()
    {
        for(int i = start; i < end; ++i)
        {
            sum += arr[i];
        }        
    }

    public int getPartialSum()
    {
        return this.sum;
    }
}
