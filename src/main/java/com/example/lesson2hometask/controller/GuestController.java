package com.example.lesson2hometask.controller;

import com.example.lesson2hometask.guest.Guest;
import com.example.lesson2hometask.room.MyRoom;
import com.example.lesson2hometask.service.GuestService;
import com.example.lesson2hometask.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/guests")
@RestController
@RequiredArgsConstructor
public class GuestController {

    GuestService guestService;


    @GetMapping("/guests")
    public List<Guest> readAll(){
        return guestService.getAllGuests();
    }


    @GetMapping("/guests/{id}")
    public Guest getByGuestId(@PathVariable Long id){
        return guestService.getGuestById(id);
    }

    @PostMapping("/guests")
    public Guest create(@RequestBody Guest guest) {
        return guestService.addGuest(guest);

    }

    @DeleteMapping("/rooms/{id}")
    public void deleteRoom(@RequestBody Long id) {
        guestService.deleteGuestById(id);
    }


    @PutMapping("/rooms/{id}")
    public ResponseEntity<Guest> updateRoom(@RequestBody Guest guest, @PathVariable Long id) {
        Guest update = guestService.update(id, guest);
        return ResponseEntity.ok(update);
    }










}
