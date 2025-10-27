package com.codearena.backend.controller;


import com.codearena.backend.dto.RoomRequestDTO;
import com.codearena.backend.dto.RoomResponseDTO;
import com.codearena.backend.dto.StandardResponse;
import com.codearena.backend.entity.Room;
import com.codearena.backend.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    @Autowired
    private RoomService roomService;

    // ✅ Create a room
    @PostMapping("/create")
    public ResponseEntity<?> createRoom(@RequestHeader("Authorization") String token, @RequestBody RoomRequestDTO roomRequestDTO) {
        RoomResponseDTO response = roomService.createRoom(roomRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(StandardResponse.success("Room created successfully", response));
    }

    @PostMapping("/join")
    public ResponseEntity<?> joinRoom(@RequestHeader("Authorization") String token,@RequestParam int roomCode) {
        RoomResponseDTO response = roomService.joinRoom(roomCode);
        return ResponseEntity.ok(StandardResponse.success("Joined room successfully", response));
    }

    @GetMapping("/{roomCode}")
    public ResponseEntity<?> getRoomDetails(@PathVariable int roomCode) {
        RoomResponseDTO response = roomService.getRoomDetails(roomCode);
        return ResponseEntity.ok(StandardResponse.success("Room details fetched", response));
    }

    @PostMapping("/start")
    public ResponseEntity<?> startRoom(@RequestParam int roomCode) {
        RoomResponseDTO response = roomService.startRoom(roomCode);
        return ResponseEntity.ok(StandardResponse.success("Room started successfully", response));
    }

}
