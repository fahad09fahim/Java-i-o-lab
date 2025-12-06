
package myPackage;

import java.io.*;



public class textFileOperation {
   

    // access and write in file
    public void writeFile(String content, String filePath) {
        try {
            
            //access file path
            File file = new File(filePath);
            
         
            //if File is not exist create new file
            if(!file.exists()){
                file.createNewFile();
            }

            //access filewith fileWriter and buffer it
            FileWriter fw = new FileWriter(file); 
            BufferedWriter bw = new BufferedWriter(fw);

            //insert content 
            bw.write(content);
            
            //close buffer writer
            bw.close(); 
            System.out.println(" ");
            System.out.println("✅---Successfully wrote to file.---");
            System.out.println(" ");

        } catch (IOException ioe) {            
            System.out.println("Error writing file: " + ioe.getMessage());
        }
    }

    // append text to file
    public void appendFile(String content, String filePath) {
        try {
            
            FileWriter fw = new FileWriter(filePath, true); 
            BufferedWriter bw = new BufferedWriter(fw);
            
            //add new line 
            bw.newLine(); 
            //append new text
            bw.write(content);
            
            bw.close();
            System.out.println(" ");
            System.out.println("✅---Successfully appended to file.---");
            System.out.println(" ");

        } catch (IOException ioe) {
            System.out.println("Error appending file: " + ioe.getMessage());
        }
    }

    // read file content 
    public void readFile(String filePath) {
        try {
            FileReader fr = new FileReader(filePath);
            BufferedReader br = new BufferedReader(fr);

            String line;
            System.out.println("\nFile Content");
            System.out.println(" ");
            
            //read file and execute them 
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            

            br.close();

        } catch (IOException ioe) {
            System.out.println("Error reading file: " + ioe.getMessage());
        }
    }
}

