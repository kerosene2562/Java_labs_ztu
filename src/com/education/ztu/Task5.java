package com.education.ztu;

import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;

public class Task5 {
    public static void main(String[] args) {
        try(RandomAccessFile file = new RandomAccessFile("src/com/education/ztu/check.txt", "rw"))
        {
            String afterAppendStr = "";
            int pos = 187;
            file.seek(pos);
            String line;
            while((line = file.readLine()) != null)
            {
                if(line.equals("==================================================="))
                {
                    file.seek(pos);
                    while((line = file.readLine()) != null)
                    {
                        afterAppendStr += line.toString() + "\n";
                    }
                    file.seek(pos);
                    break;
                }
                pos += line.getBytes("ISO-8859-1").length + 1;
            }
            file.write("11    Шорти          Чоловічий одяг        1 400,75 ₴\n".getBytes(StandardCharsets.UTF_8));
            file.writeBytes(afterAppendStr);
            file.write("доданий текст в кінці".getBytes(StandardCharsets.UTF_8));
        }
        catch(Exception e)
        {
            System.err.println(e);
        }
    }
}
