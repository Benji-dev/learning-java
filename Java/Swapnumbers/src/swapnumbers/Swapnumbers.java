/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package swapnumbers;
import java.util.Scanner;
/**
 *
 * @author Dell
 */
public class Swapnumbers {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int z, y,temp;
        System.out.println("Enter z and y");
        Scanner sct = new Scanner (System.in);
        z = sct.nextInt();
        y = sct.nextInt();
        System.out.println("Before Swapping\n z ="+z+ "\n y=" +y);
        temp = z;
        z=y;
        y=temp;
        System.out.println("After Swapping\n z= "+z+"\ny = "+y);
        // TODO code application logic here
    }
    
}