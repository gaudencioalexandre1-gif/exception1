package entities;

import java.util.Date;

import java.text.SimpleDateFormat;

import java.util.concurrent.TimeUnit;

import exceptions.DomainException;

public class Reservation {

    private Integer roomNumber;
    private Date checkIn;
    private Date checkOut;

    private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");


    public Reservation(){

    }

    public Reservation(Integer roomNumber, Date checkIn, Date checkOut) {
        if(!checkOut.after(checkIn)){
            throw new DomainException("Error in reservation: Check-Out date must be after CheckIn date!");
        }
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public Integer getRoomNumber(){
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber){
        this.roomNumber = roomNumber;
    }

    public Date getCheckIn(){
        return checkIn;
    }

    public Date getCheckOut(){
        return checkOut;
    }

    public Long duration(){
        long diference = checkOut.getTime() - checkIn.getTime();
        return TimeUnit.DAYS.convert(diference,TimeUnit.MILLISECONDS);
    }

    public void updateDate(Date checkIn, Date checkOut) {
        Date now = new Date();
        if(checkIn.before(now) || checkOut.before(now)){
            throw new DomainException("Reservation dates for update must be future dates!");
        }
        if(!checkOut.after(checkIn)){
            throw new DomainException("Error in reservation: Check-Out date must be after CheckIn date!");
        }
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    @Override
    public String toString(){
        return "Reservation: Room "+roomNumber+", check-In: "
        +sdf.format(checkIn)+", check-Out: "+sdf.format(checkOut)+", "+duration()+" nights";
    }

}
