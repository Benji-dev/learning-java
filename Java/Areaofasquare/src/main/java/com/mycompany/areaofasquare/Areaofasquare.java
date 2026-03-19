/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.areaofasquare;

/**
 *
 * @author Dell
 */
public class Areaofasquare {

    public static void main(String[] args) {
        int s;
        System.out.println("Enter the dimensions of the square");
                Scanner sct=new Scanner(System.in);
                s=sct.nextInt();
                double area= s* s;
                        System.out.println("The Area ofthe square is"+ area);
    }
}
