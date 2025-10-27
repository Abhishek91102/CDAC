package com.codearena.backend.service;

import com.codearena.backend.dto.RoomRequestDTO;
import com.codearena.backend.dto.RoomResponseDTO;
import com.codearena.backend.entity.Room;

public interface RoomService {
    RoomResponseDTO createRoom(RoomRequestDTO roomRequestDTO);

    RoomResponseDTO joinRoom(int roomCode);

    RoomResponseDTO startRoom(int roomCode);

    RoomResponseDTO getRoomDetails(int roomCode);
}
