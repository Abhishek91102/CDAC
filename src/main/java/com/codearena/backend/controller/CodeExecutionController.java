package com.codearena.backend.controller;
import com.codearena.backend.dto.CodeExecutionDTO;
import com.codearena.backend.service.CodeExecutionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class CodeExecutionController {

    @Autowired
    private CodeExecutionService codeExecutionService;

    @PostMapping("/execute")
    public String executeCode(@RequestBody CodeExecutionDTO request) {
        return codeExecutionService.executeCode(request);

//        return codeExecutionService.executeCode(
//                request.getLanguage(),
//                request.getVersion(),
//                request.getCode(),
//                request.getStdin()
//        );
    }
}

