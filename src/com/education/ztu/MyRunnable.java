package com.education.ztu;

public class MyRunnable implements Runnable {
    boolean isRunning = false;
    public void run()
    {
        this.isRunning = true;
        for(int i = 0; i <= 10000; i++)
        {
            if(Thread.currentThread().isInterrupted())
            {
                System.err.println("Розрахунок завершено!!!");
                return;
            }
            if(i % 10 == 0 && i != 0 && isRunning)
                System.out.println(i);
        }
    }
}
