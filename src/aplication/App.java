package aplication;

import java.util.Date;

import java.text.SimpleDateFormat;

import java.text.ParseException;

import java.util.Scanner;

import entities.Reservation;

import exceptions.DomainException;

public class App {
    public static void main(String []args) {

        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        try{
            System.out.print("Room number: ");
            Integer roomNumber = sc.nextInt();

            System.out.print("Check-in date: ");
            Date checkIn = sdf.parse(sc.next());

            System.out.print("Check-out date: ");
            Date checkOut = sdf.parse(sc.next());

            Reservation reservation = new Reservation(roomNumber,checkIn,checkOut);
            System.out.println("\n======================RESERVATION DATES=================================\n");
            System.out.print(reservation);

            System.out.println("\n");

            System.out.println("Enter data to update the reservation: ");
            
            System.out.print("Check-in date: ");
            checkIn = sdf.parse(sc.next());

            System.out.print("Check-Out date: ");
            checkOut = sdf.parse(sc.next());
            
            
            reservation.updateDate(checkIn,checkOut);
            System.out.println("\n======================UPDATE RESERVATION DATES==========================\n");
            System.out.print(reservation);
        }
        catch(ParseException e){
            System.out.println("Invalid date format!");
        }
        catch(DomainException e){
            System.out.println(e.getMessage());
        }
        catch(RuntimeException e){
            System.out.println("Unexpected error!");
        }
    
        System.out.println("\n");

        sc.close();
    }
}
