package com.education.ztu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Task7 {
    public static void main(String[] args) {
        Integer[] nums = {10,12,3,7,5};
        List<Integer> intList = Arrays.asList(nums);
        System.out.println("List: " + intList);

        Collections.sort(intList);
        System.out.println("List after sorting: " + intList);

        int searchRes = Collections.binarySearch(intList, 10);
        System.out.println("result after binary searching key '10' (index): " + searchRes);

        Collections.reverse(intList);
        System.out.println("Reversed list: " + intList);

        Collections.shuffle(intList);
        System.out.println("Shuffled list: " + intList);

        int max = Collections.max(intList);
        int min = Collections.min(intList);

        System.out.println("min: " + min + " max: " + max);

        List<Integer> copyList = new ArrayList<Integer>(intList.size());
        for (int i = 0; i < intList.size(); i++) {
            copyList.add(0);
        }
        Collections.copy(copyList, intList);
        System.out.println("copy of list: " + copyList);

        Collections.rotate(intList, 2);
        System.out.println("rotate by 2: " + intList);

        Collection<Integer> checkedCollection = Collections.checkedCollection(intList, Integer.class);
        System.out.println("Checked collection: " + checkedCollection);

        System.out.println("frequency of 3: " + Collections.frequency(intList, 3));

        Collections.fill(intList, 7);
        System.out.println("List after fill '7': " + intList);
    }
}
