package com.example.lesson2hometask.service;

import com.example.lesson2hometask.guest.Guest;
import com.example.lesson2hometask.repository.GuestRepository;
import com.example.lesson2hometask.repository.RoomRepository;
import com.example.lesson2hometask.room.MyRoom;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuestService {


    GuestRepository guestRepository;
    public GuestService(RoomRepository roomRepository, GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    public List<Guest> getAllGuests(){
        return guestRepository.findAll();
    }


    public Guest getGuestById(Long id){
        return guestRepository.findById(id).get();
    }


    public Guest addGuest(Guest guest){
        return guestRepository.save(guest);
    }

    public Guest update(Long id,  Guest guest) {
        return guestRepository.findById(id).orElseThrow(() -> new RuntimeException("Task with id " + id + " does not exist"));
    }


    public void deleteGuestById(Long id){
        guestRepository.deleteById(id);
    }













}
