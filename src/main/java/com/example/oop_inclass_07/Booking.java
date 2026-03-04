package com.example.oop_inclass_07;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Booking {
    private int bookingId;
    private int bookingTag;

    private String studentEmail;
    private String bookingDate;

    private int startHour;
    private int durationHours;

    public int getBookingId() {
        return bookingId;
    }
    public void setBookingId(int id) {
        this.bookingId = id;
    }

    public int getBookingTag() {
        return bookingTag;
    }
    public void setBookingTag(int tag) {
        this.bookingTag = tag;
    }

    public int getStudentEmail() {
        return studentEmail;
    }
    public void setStudentEmail(String email) {
        this.studentEmail = email;
    }

    public int getBookingDate() {
        return bookingDate;
    }
    public void setBookingDate(String date) {
        this.bookingDate = date;
    }

    public int getStartHour() {
        return startHour;
    }
    public void setStartHour(int hour) {
        this.startHour = hour;
    }

    public int getDurationHours() {
        return durationHours;
    }
    public void setDurationHours(int hours) {
        this.durationHours = hours;
    }
}
