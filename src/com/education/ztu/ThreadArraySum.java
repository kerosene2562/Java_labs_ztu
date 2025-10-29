package com.education.ztu;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ThreadArraySum 
{
    public void calc(RandomArr randArr)
    {
        double timeStart = System.currentTimeMillis();
        int threadsCount = 5;
        ExecutorService service = Executors.newFixedThreadPool(threadsCount);

        int partOfArr = randArr.arr.length / threadsCount;
        CalcThread[] threads = new CalcThread[threadsCount];
        Future<?>[] futures = new Future[threadsCount];

        for(int i = 0; i < threadsCount; ++i)
        {
            threads[i] = new CalcThread(randArr.arr, partOfArr * i, partOfArr * (i + 1));
            futures[i] = service.submit(threads[i]);
        }

        try 
        {
            for (Future<?> future : futures) 
            {
                future.get();
            }
        } 
        catch (Exception e) 
        {
            System.err.println(e);
        }

        service.shutdown();

        int sum = 0;
        for (CalcThread thread : threads) {
            sum += thread.getPartialSum();
        }
        double timeEnd = System.currentTimeMillis();
        System.out.println("multithreads calc sum: " + sum);
        System.out.println("time: " + (timeEnd - timeStart) + "ms");
    }
}
