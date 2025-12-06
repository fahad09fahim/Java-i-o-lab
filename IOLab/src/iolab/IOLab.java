package iolab;
import myPackage.*;
import java.util.Scanner; 


public class IOLab {

    public static void main(String[] args) {
        // scanner for user input
        Scanner scanner = new Scanner(System.in);
        textFileOperation ob = new textFileOperation();
        
        // file path (i'm using linux that's why my path look like this)
        String fileName = "/home/fahim/Desktop/MyFile/myfile.txt";

        
        System.out.println("Enter text to write into file: ");
        String userWriteText = scanner.nextLine(); 
        
        // user first input
        ob.writeFile(userWriteText, fileName);
        
        // append second input
        System.out.println("Enter text to add into file: ");
        String userAppendText = scanner.nextLine();
        
        // add second line 
        ob.appendFile(userAppendText, fileName);

        // read file content
        ob.readFile(fileName);
        
        
        scanner.close(); 
    }
}