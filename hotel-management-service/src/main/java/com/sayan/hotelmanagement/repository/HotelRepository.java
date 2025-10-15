package com.sayan.hotelmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sayan.hotelmanagement.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long> {}
