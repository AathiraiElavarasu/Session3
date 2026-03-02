package quiz5;

import java.io.*; 

public class TestFileStream { 
    public static void main(String[] args) { 
        try { 
            FileOutputStream fos = new FileOutputStream("data.txt"); 
            fos.write("Hello Java".getBytes()); 
            fos.close(); 
             
            FileInputStream fis = new FileInputStream("data.txt"); 
            int i; 
            while((i = fis.read()) != -1) { 
                System.out.print((char)i); 
            } 
            fis.close(); 
        } catch(IOException e) { 
            e.printStackTrace(); 
        } 
    } 
}