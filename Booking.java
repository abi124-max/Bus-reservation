
package com.mycompany.busreservation_miniproject;
import java.util.*;
import java.text.*;

public class Booking {
    String name;
    int busNo;
    Date date;

    Booking() { // Constructor used for creating value for the class instance
        Scanner b= new Scanner(System.in);

        System.out.println("Enter your name:");
        name = b.nextLine();

        System.out.println("Enter your bus number:");
        busNo = b.nextInt();

        // Clear the buffer
       b.nextLine();

        System.out.println("Enter your date in the format of dd-MM-yyyy:");
        String dateInput = b.nextLine();

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

        try {
            date = dateFormat.parse(dateInput);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public boolean isAvailable(ArrayList<Buses> buses, ArrayList<Booking> booked) {
        int capacity = 0;
        for (Buses bus : buses) {
            if (bus.busno == busNo) {
                capacity = bus.getcapacity(); // Assuming Buses has a getCapacity method
                // Exit the loop once the bus is found
            }
        }

        int bookedCount = 0;
        for (Booking booking : booked) {
            if (booking.busNo == this.busNo) {
                bookedCount++;
            }
        }

        return bookedCount < capacity?true:false;
    }

    // No changes needed for the Buses class here since you have your own implementation
}
