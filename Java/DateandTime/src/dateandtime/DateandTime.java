/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dateandtime;

/**
 *
 * @author Dell
 */
import java.util.*;
public class DateandTime {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int day,month,year;
        int second,minute,hour;
        GregorianCalendar date = new GregorianCalendar();
        day= date.get(Calendar.DAY_OF_MONTH);
        month=date.get(Calendar.MONTH);
        year=date.get(Calendar.YEAR);
        second=date.get(Calendar.SECOND);
        minute=date.get(Calendar.MINUTE);
        hour=date.get(Calendar.HOUR);
        System.out.println("Current date is "+day+"/"+(month+1)+"/"+year);
        System.out.println("current time is "+hour+":"+minute+":"+second);
        // TODO code application logic here
    }
    
}
