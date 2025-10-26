package com.education.ztu;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;

public class CopyWork {
    public static void copyTextFile(String file, String copyFile)
    {
        try(BufferedReader reader = new BufferedReader(new FileReader("src/com/education/ztu/" + file)))
        {
            BufferedWriter writer = new BufferedWriter(new FileWriter("src/com/education/ztu/" + copyFile));
            
            String line;
            while((line = reader.readLine()) != null)
            {
                writer.write(line + "\n");
            }
            writer.close();
        }
        catch(Exception e)
        {
            System.err.println(e);
        }
    }

    public static void copyImg(String img, String copyImg)
    {
        try(FileInputStream inputStream = new FileInputStream("src/com/education/ztu/" + img))
        {
            FileOutputStream outputStream = new FileOutputStream("src/com/education/ztu/" + copyImg);
            int i;
            while((i = inputStream.read()) != -1)
            {
                outputStream.write(i);
            }
            outputStream.close();
        }
        catch(Exception e)
        {
            System.err.println(e);
        }
    }
}
