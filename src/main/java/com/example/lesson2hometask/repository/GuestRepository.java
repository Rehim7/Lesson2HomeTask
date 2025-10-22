package com.example.lesson2hometask.repository;

import com.example.lesson2hometask.guest.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.authentication.jaas.JaasPasswordCallbackHandler;

public interface GuestRepository extends JpaRepository<Guest,Long> {









}
