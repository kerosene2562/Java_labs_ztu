package com.education.ztu;

public class Task3 {
    public static void main(String[] args) {
        MyRunnable runnable1 = new MyRunnable();
        MyRunnable runnable2 = new MyRunnable();
        MyRunnable runnable3 = new MyRunnable();
        Thread thread1 = new Thread(runnable1);
        Thread thread2 = new Thread(runnable2);
        Thread thread3 = new Thread(runnable3);
        thread1.start();
        thread2.start();
        thread3.start();
        try
        {
            Thread.sleep(2000);
            thread1.interrupt();
            thread2.interrupt();
            thread3.interrupt();
        }
        catch(Exception e)
        {
            System.err.println(e);
        }

    }
}
