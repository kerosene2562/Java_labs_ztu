package com.education.ztu;

import java.util.Scanner;

public class Reader extends Thread
{
    public InputData data;

    public Reader(InputData data)
    {
        this.data = data;
    }

    public void run()
    {
        while (true) 
        {
            synchronized(data)
            {
                System.out.println("введіть дані для друку:");
                Scanner scanner = new Scanner(System.in);
                data.input = scanner.nextLine();
                data.notify();
                try{
                    data.wait(1000);
                }
                catch(Exception e)
                {
                    System.err.println(e);
                }
            }
        }
    }
}
