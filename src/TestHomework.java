import java.util.Calendar;
import java.util.Date;

public class TestHomework {
    public static void main (String[] args){
        Date now=new Date();
        Homework hw= new Homework("SENG 211-OOP","Prepare a slide about Array vs ArrayList and Date class",now);
        hw.printInfo();

        Calendar cal=Calendar.getInstance();
        cal.set(2025,Calendar.DECEMBER,10,23,59);
        Date deadline= cal.getTime();
        Homework hw2= new Homework("CENG 201-Algorithms","BST",deadline);
        hw2.printInfo();


    }



}

