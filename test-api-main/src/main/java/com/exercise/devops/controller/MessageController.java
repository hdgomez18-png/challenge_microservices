package com.exercise.devops.controller;

import com.exercise.devops.dto.MessageDto;
import com.exercise.devops.dto.MessageDtoResp;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
//@CrossOrigin(origins = "")
@AllArgsConstructor
public class MessageController {


    @PostMapping(path = "/devops", consumes = "application/json", produces = "application/json")
    public ResponseEntity<MessageDtoResp> postTest(@RequestBody MessageDto request) {
        if (request == null || request.getMessage() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "message is required");
        }
        MessageDtoResp response = new MessageDtoResp(request.getMessage());
        return ResponseEntity.ok(response);
    }
}
