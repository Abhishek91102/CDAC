package com.codearena.backend.repository;

import com.codearena.backend.entity.Room;
import com.codearena.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<Room,String> {
    Optional<Room> findByRoomCode(int roomCode);
}
