package com.sayan.hotelmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sayan.hotelmanagement.entity.Hotel;
import com.sayan.hotelmanagement.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {
    Room findByHotelIdAndRoomNumber(Long id, Long roomNumber);
}
