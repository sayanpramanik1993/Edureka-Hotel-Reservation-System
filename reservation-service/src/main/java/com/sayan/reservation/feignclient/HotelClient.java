package com.sayan.reservation.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.sayan.reservation.model.Hotel;
import com.sayan.reservation.model.RoomResponse;

@FeignClient(name = "hotel-service", path = "/api/v1/hotels")
public interface HotelClient {
    @GetMapping("/{hotelId}/rooms/{roomNumber}")
    RoomResponse checkRoomAvailablity(@PathVariable("hotelId") Long hotelId,@PathVariable("roomNumber") Long roomNumber);

    @PostMapping("/{hotelId}/rooms/{roomNumber}/{roomStatus}")
    RoomResponse updateRoom(@PathVariable("hotelId") Long hotelId, @PathVariable("roomNumber") Long roomNumber,
                            @PathVariable("roomStatus") String roomStatus);

    @GetMapping("/{hotelId}")
    Hotel getHotel(@PathVariable("hotelId") Long hotelId);
}
