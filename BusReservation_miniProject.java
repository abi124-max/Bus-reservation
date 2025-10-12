package com.mycompany.busreservation_miniproject;
import java.util.*;
public class BusReservation_miniProject {

    public static void main(String[] args) {
        ArrayList<Buses>bus=new ArrayList<Buses>();
        ArrayList<Booking>booked=new ArrayList<Booking>();
//collection of array list where it collect the array of list buses and get bus list as a array
     bus.add(new Buses(1,true,2));
      bus.add(new Buses(2,false,60));
       bus.add(new Buses(3,true,200));
        bus.add(new Buses(4,true,80));
         bus.add(new Buses(5,false,40));
         for( Buses b:bus)//where the buses class craete a (b) object and stored all the bus object into b
         {
             b.dispalybusinfo();
             
         }
        int userop=1;
        while(userop==1){
            Scanner  b=new Scanner(System.in);
            System.out.println("enter your option");
           userop=b.nextInt();
            if(userop==1){
                 Booking booking=new Booking();
                 if( booking.isAvailable(bus,booked)){
                     
                    booked.add(booking);
                    System.out.println("your booking is confirmed");
    }
                 else{
                     System.out.println("your bus is filled please kindly choose different bus or date");
                 }
}
        }
    }
}
       
