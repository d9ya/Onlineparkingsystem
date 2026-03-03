package com.example.onlineparkingsystem.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.onlineparkingsystem.model.BookingModel
import com.example.onlineparkingsystem.repository.BookingRepo

class BookingViewModel(private val repo: BookingRepo) : ViewModel() {

    // LiveData for single booking
    private val _booking = MutableLiveData<BookingModel?>()
    val booking: LiveData<BookingModel?>
        get() = _booking

    // LiveData for all bookings
    private val _allBookings = MutableLiveData<List<BookingModel>?>()
    val allBookings: LiveData<List<BookingModel>?>
        get() = _allBookings

    // Save booking
    fun saveBooking(
        model: BookingModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.saveBooking(model) { success, message ->
            callback(success, message)
        }
    }

    // Get booking by ID
    fun getBookingById(bookingId: String) {
        repo.getBookingById(bookingId) { success, booking ->
            if (success) {
                _booking.postValue(booking)
            } else {
                _booking.postValue(null)
            }
        }
    }

    // Get all bookings
    fun getAllBookings() {
        repo.getAllBookings { success, bookings ->
            if (success) {
                _allBookings.postValue(bookings)
            } else {
                _allBookings.postValue(emptyList())
            }
        }
    }

    // Delete booking
    fun deleteBooking(
        bookingId: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.deleteBooking(bookingId) { success, message ->
            callback(success, message)
        }
    }

    // Update booking
    fun updateBooking(
        bookingId: String,
        model: BookingModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.updateBooking(bookingId, model) { success, message ->
            callback(success, message)
        }
    }
}