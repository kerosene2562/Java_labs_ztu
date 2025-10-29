package com.education.ztu;

public class Printer extends Thread
{
    public InputData data;

    public Printer(InputData data)
    {
        this.data = data;
    }

    public void run()
    {
        while (true) {
            synchronized(data)
            {
                while (data.input.equals("")) 
                {
                    try 
                    {
                        data.wait();
                    } 
                    catch (Exception e) 
                    {
                        System.err.println(e);
                    }
                }
                System.out.println("введені дані: " + data.input);
                data.input = "";
                data.notify();
            }
        }
    }
}
