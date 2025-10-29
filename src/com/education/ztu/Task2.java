package com.education.ztu;

public class Task2 {
    public static void main(String[] args) {
        MyThread thread = new MyThread();
        System.out.println("name of thread: " + thread.getName() + "\npriority: " + thread.getPriority() + "\nis alive: " + thread.isAlive() + "\nis daemon: " + thread.isDaemon());

        thread.setName("new name");
        thread.setPriority(3);
        System.out.println("new name of thread: " + thread.getName() + "\nnew priority: " + thread.getPriority());
        System.out.println("thread state: " + thread.getState());
        thread.start();
        System.out.println("thread state after start: " + thread.getState());
        try
        {
            thread.join();
            Thread mainThread = Thread.currentThread();
            System.out.println("main thread name: " + mainThread.getName() + "\nmain priority: " + mainThread.getPriority());
            System.out.println("thread state after join: " + thread.getState());
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
