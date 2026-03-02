package quiz5;

import java.io.File; 

public class TestFile { 
    public static void main(String[] args) { 
        File f = new File("example.txt"); 
        if(f.exists()) { 
            System.out.println("File exists: " + f.getName()); 
        } else { 
            System.out.println("File does not exist"); 
        } 
    } 
}