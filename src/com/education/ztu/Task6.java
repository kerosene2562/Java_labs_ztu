package com.education.ztu;

import java.io.File;

public class Task6 {
    public static void main(String[] args) {
        try
        {
            File dir = new File("src/com/education/ztu/inner_directory");
            dir.mkdir();
            System.out.println("absolute path: " + dir.getAbsolutePath());
            System.out.println("parent dir name: " + dir.getParent());
            File file1 = new File("src/com/education/ztu/inner_directory/file1.txt");
            File file2 = new File("src/com/education/ztu/inner_directory/file2.txt");

            if(file1.createNewFile())
                System.out.println("file1 was created!");
            if(file2.createNewFile())
                System.out.println("file2 was created!");

            if(file1.delete())
                System.out.println("file1 was deleted!");

            File newDir = new File("src/com/education/ztu/renamed_inner_directory");
            if(dir.renameTo(newDir))
                System.out.println("inner_directory renamed to " + dir.getName());


            File dirForFiles = new File("src/com/education/ztu/directory_for_files");
            System.out.println("list of dirs and files in directory_for_files:");
            for (File file : dirForFiles.listFiles()) {
                System.out.print("name: " + file.getName());
                if(file.isFile())
                {
                    System.out.print(", type: file");
                }
                else
                {
                    System.out.print(", type: directory");
                }
                System.out.println(", size: " + file.length() + " byte");
            }
        }
        catch(Exception e)
        {
            System.err.println(e);
        }
    }
}
