package com.education.ztu;

public class Task7 
{
    public static void main(String[] args) {
        RandomArr randArr = new RandomArr();
        ArraySum arrSum = new ArraySum(randArr.arr);
        arrSum.printSum();

        ThreadArraySum tArraySum = new ThreadArraySum();
        tArraySum.calc(randArr);
    }
}
