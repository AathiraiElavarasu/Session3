package quiz5;
import java.io.*; 

public class TestBuffered{ 
    public static void main(String[] args) { 
        try { 
            BufferedWriter bw = new BufferedWriter(new FileWriter("buffer.txt")); 
            bw.write("Buffered Writer Example"); 
            bw.close(); 
             
            BufferedReader br = new BufferedReader(new FileReader("buffer.txt")); 
            String line; 
            while((line = br.readLine()) != null) { 
                System.out.println(line); 
            } 
            br.close(); 
        } catch(IOException e) { 
            e.printStackTrace(); 
        } 
    } 
} 

