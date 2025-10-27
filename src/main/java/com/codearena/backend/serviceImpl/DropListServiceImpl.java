package com.codearena.backend.serviceImpl;

import com.codearena.backend.dto.DropListDTO;
import com.codearena.backend.entity.DropList;
import com.codearena.backend.repository.DropListRepository;
import com.codearena.backend.service.DropListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DropListServiceImpl implements DropListService {
    @Autowired
    private DropListRepository dropListRepository;

    @Override
    public DropListDTO createDropList(DropListDTO dropListDTO) {
        DropList dropList = new DropList(dropListDTO.getLabelKey(), dropListDTO.getOptionValue());

        return toDTO(dropListRepository.save(dropList));
    }

    public DropListDTO toDTO(DropList dropList) {
        DropListDTO dropListDTO = new DropListDTO();
        dropListDTO.setId(dropList.getId());
        dropListDTO.setLabelKey(dropList.getLabelKey());
        dropListDTO.setOptionValue(dropList.getOptionValue());
        return dropListDTO;
    }

}
