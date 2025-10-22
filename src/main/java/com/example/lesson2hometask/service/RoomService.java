package com.example.lesson2hometask.service;

import com.example.lesson2hometask.repository.RoomRepository;
import com.example.lesson2hometask.room.MyRoom;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {
    RoomRepository roomRepository;
    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<MyRoom> getAllRooms(){
        return roomRepository.findAll();
    }


    public MyRoom getRoomById(Long id){
        return roomRepository.findById(id).get();
    }


    public MyRoom addRoom(MyRoom room){
        return roomRepository.save(room);
    }


    public MyRoom update(Long id,  MyRoom room) {
        return roomRepository.findById(id).orElseThrow(() -> new RuntimeException("Task with id " + id + " does not exist"));
    }


    public void deleteRoomById(Long id){
        roomRepository.deleteById(id);
    }

    public List<MyRoom> getAvailableRooms(){
        return roomRepository.getMyRoomByAvailable(true);
    }


}










