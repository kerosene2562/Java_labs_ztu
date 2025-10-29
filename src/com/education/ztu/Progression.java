package com.education.ztu;

public class Progression implements Runnable 
{
    private static int result = 1;
    private static Object lock = new Object();

    @Override
    public void run()
    {
        synchronized(lock)
        {
            for(int i = 0; i < 100; ++i)
            {
                printRes();
                try
                {
                    Thread.sleep(200);
                }
                catch(Exception e)
                {
                    System.err.println(e);
                }
            }
        }
    }

    private static void printRes()
    {
        System.out.print(result + " ");
        result++;
    }
}
