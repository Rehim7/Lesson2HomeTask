package com.example.lesson2hometask.repository;

import com.example.lesson2hometask.guest.Guest;
import com.example.lesson2hometask.room.MyRoom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<MyRoom,Long> {


    List<MyRoom> getMyRoomByAvailable(boolean available);
}
