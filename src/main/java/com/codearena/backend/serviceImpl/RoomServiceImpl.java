package com.codearena.backend.serviceImpl;

import com.codearena.backend.dto.RoomRequestDTO;
import com.codearena.backend.dto.RoomResponseDTO;
import com.codearena.backend.entity.Room;
import com.codearena.backend.entity.User;
import com.codearena.backend.entity.UserDetails;
import com.codearena.backend.repository.DropListRepository;
import com.codearena.backend.repository.RoomRepository;
import com.codearena.backend.repository.UserDetailsRepository;
import com.codearena.backend.repository.UserRepository;
import com.codearena.backend.service.RoomService;
import com.codearena.backend.utils.constant.Difficulty;
import com.codearena.backend.utils.constant.Status;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class RoomServiceImpl implements RoomService {
    @Autowired
    private RoomRepository roomRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserServiceImpl userService;
    @Autowired
    private DropListRepository dropListRepository;
    @Autowired
    private UserDetailsRepository userDetailsRepository;
    @Override
    public RoomResponseDTO createRoom(RoomRequestDTO roomRequestDTO) {

        Room room = new Room();
        room.setJoinBy(null);
        room.setRoomCode(generateRoomCode());
        room.setStatus(Status.WAITING);
        room.setQuestionType(dropListRepository.findById(roomRequestDTO.getQuestionType()).get()); // Replace with DropList fetch if applicable
        room.setNoOfQuestion(roomRequestDTO.getNoOfQuestions());
        room.setDifficulty(Difficulty.valueOf(roomRequestDTO.getDifficulty().toUpperCase()));


        return mapToDTO(roomRepository.save(room));

    }

    @Override
    public RoomResponseDTO joinRoom(int roomCode) {
        Room room = roomRepository.findByRoomCode(roomCode)
                .orElseThrow(() -> new EntityNotFoundException("Room not found with code: " + roomCode));

        if (room.getJoinBy() != null) {
            throw new IllegalStateException("Room is already full");
        }

        User joiningUser = userService.getCurrentUser();

        room.setJoinBy(joiningUser);
        roomRepository.save(room);

        return mapToDTO(room);
    }

    @Override
    public RoomResponseDTO startRoom(int roomCode) {
        Room room = roomRepository.findByRoomCode(roomCode)
                .orElseThrow(() -> new EntityNotFoundException("Room not found with ID: " + roomCode));

        if (room.getJoinBy() == null) {
            throw new IllegalStateException("Cannot start room — waiting for another player to join.");
        }

        room.setStatus(Status.ACTIVE);
        room.setExpiryTime(LocalDateTime.now().plusMinutes(30)); // ⏰ 30 minutes expiry
        roomRepository.save(room);

        return mapToDTO(room);
    }

    @Override
    public RoomResponseDTO getRoomDetails(int roomCode) {
        Room room = roomRepository.findByRoomCode(roomCode)
                .orElseThrow(() -> new EntityNotFoundException("Room not found with ID: " + roomCode));
        return mapToDTO(room);
    }

    private RoomResponseDTO mapToDTO(Room room) {
        RoomResponseDTO dto = new RoomResponseDTO();
        dto.setId(room.getId());
        dto.setRoomCode(room.getRoomCode());
        dto.setStatus(room.getStatus());
        dto.setNoOfQuestion(room.getNoOfQuestion());
        dto.setDifficulty(room.getDifficulty());
        dto.setQuestionType(room.getQuestionType() != null ? room.getQuestionType().getOptionValue() : null);
        dto.setCreatedAt(room.getCreationDate());
        dto.setExpiryTime(room.getExpiryTime());
        dto.setCreatedByName(room.getCreatedBy());

        dto.setJoinedByName(room.getJoinBy() != null ? userDetailsRepository.findByUserId(room.getJoinBy().getId()).map(UserDetails::getName).orElse(null) : null);
        return dto;
    }

    /**
     * Utility: Generate random 6-digit room code
     */
    private int generateRoomCode() {
        Random random = new Random();
        return 100000 + random.nextInt(900000);
    }
}
