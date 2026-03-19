/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package largestofthreenumbers;

/**
 *
 * @author Dell
 */
import java.util.Scanner;
public class Largestofthreenumbers {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int a,b,c;
                System.out.println("Enter three intergers");
                Scanner sct=new Scanner(System.in);
                a=sct.nextInt();
                b=sct.nextInt();
                c=sct.nextInt();
                if(a>b&&b>c)
                    System.out.println("1st number is largest");
                else if(b>a&&b>c)
                    System.out.println("2nd number is the largest");
                else if(c>a&&c>b)
                    System.out.println("3rd number is the largest");
                else
                    System.out.println("Number are not distinct");
    }
}
                //Java program to demonstrate BufferReader
                        import java.io.BufferedReader;
                        import java.io.IOException;
                        import java.io.InputStreamReader;
                        public class Test {
                            public static void main(String[]args)
                                    throws IOException
                            {
                                BufferedReader reader = new BufferedReader(
                                        new InputStreamReader(System.in));
                                String name = reader.readLine();
                                System.out.println(name);
                            
        // TODO code application logic here
    }
    
}