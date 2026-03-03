package com.example.onlineparkingsystem.repository;

import com.example.onlineparkingsystem.model.BookingModel;
import java.util.List;

public interface BookingRepo {

    void saveBooking(BookingModel booking, BookingCallback callback);

    void getBookingById(String bookingId, SingleBookingCallback callback);

    void getAllBookings(BookingListCallback callback);

    void updateBooking(String bookingId, BookingModel booking, BookingCallback callback);

    void deleteBooking(String bookingId, BookingCallback callback);

    interface BookingCallback {
        void onComplete(boolean success, String message);
    }

    interface SingleBookingCallback {
        void onComplete(boolean success, BookingModel booking);
    }

    interface BookingListCallback {
        void onComplete(boolean success, List<BookingModel> bookings);
    }
}