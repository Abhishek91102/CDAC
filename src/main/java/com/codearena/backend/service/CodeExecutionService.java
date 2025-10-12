package com.codearena.backend.service;

import com.codearena.backend.dto.CodeExecutionDTO;

public interface CodeExecutionService {
    String executeCode(CodeExecutionDTO request);
}
