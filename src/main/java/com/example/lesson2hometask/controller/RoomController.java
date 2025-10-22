package com.example.lesson2hometask.controller;

import com.example.lesson2hometask.room.MyRoom;
import com.example.lesson2hometask.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/room")
@RestController
@RequiredArgsConstructor
public class RoomController {
RoomService roomService;


    @GetMapping("/rooms")
    public List<MyRoom> readAll(){
        return roomService.getAllRooms();
    }


    @GetMapping("/rooms/{id}")
    public MyRoom getByRoomId(@PathVariable Long id){
        return roomService.getRoomById(id);
    }

    @PostMapping("/rooms")
    public MyRoom create(@RequestBody MyRoom room) {
        return roomService.addRoom(room);

    }

    @DeleteMapping("/rooms/{id}")
    public void deleteRoom(@RequestBody Long id) {
        roomService.deleteRoomById(id);
    }

    @PostMapping("/rooms/available")
    public void getAvailableRooms() {
        roomService.getAvailableRooms();
    }


    @PutMapping("/rooms/{id}")
    public ResponseEntity<MyRoom> updateRoom(@RequestBody MyRoom room, @PathVariable Long id) {
        MyRoom update = roomService.update(id, room);
        return ResponseEntity.ok(update);
    }












}
