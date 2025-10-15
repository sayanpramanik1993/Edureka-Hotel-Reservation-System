package com.sayan.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sayan.reservation.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {}
