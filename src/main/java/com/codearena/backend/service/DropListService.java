package com.codearena.backend.service;

import com.codearena.backend.dto.DropListDTO;
import com.codearena.backend.entity.DropList;

public interface DropListService {
    DropListDTO createDropList(DropListDTO dropListDTO);
}
