package com.education.ztu;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

public class Task7 {
    public static void main(String[] args) 
    {
        try(ZipOutputStream zip = new ZipOutputStream(new FileOutputStream("src/com/education/ztu/directory_for_files.zip")))
        {
            File dirForFiles = new File("src/com/education/ztu/directory_for_files");
            for (File file : dirForFiles.listFiles()) 
            {
                if(!file.isFile())
                    continue;
                ZipEntry entry = new ZipEntry(file.getName());
                zip.putNextEntry(entry);

                try(FileInputStream reader = new FileInputStream(file.getAbsolutePath()))
                {
                    int bytes;
                    while((bytes = reader.read()) != -1)
                    {
                        zip.write(bytes);
                    }
                    reader.close();
                }
                zip.closeEntry();
            }
            System.out.println("zip archive was created successfully!");

            try(ZipInputStream zipInput = new ZipInputStream(new FileInputStream("src/com/education/ztu/directory_for_files.zip")))
            {
                ZipEntry inputEntry;
                while((inputEntry = zipInput.getNextEntry()) != null)
                {
                    System.out.println(inputEntry.getName());
                    zipInput.closeEntry();
                }
                zipInput.close();
            }
            catch(Exception e)
            {
                System.err.println(e);
            }
        }
        catch(Exception e)
        {
            System.err.println(e);
        }
    }
}
