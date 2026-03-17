package com.jp.kafka.controllers;

import com.jp.kafka.model.Course;
import com.jp.kafka.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("kafka")
public class KafkaController {

    @Autowired
    private KafkaService kafkaService;

    private String message;

    @PostMapping("/add-course")
    @ResponseStatus(value = HttpStatus.CREATED)
    public ResponseEntity<String> addCourse(@RequestBody Course course) {
        String response = kafkaService.sendMessage(course);
        return new ResponseEntity<String>(response, HttpStatus.CREATED);
    }

    @GetMapping("/get-course")
    @ResponseStatus(value = HttpStatus.OK)
    public ResponseEntity<String> getCourse() {
        String response = kafkaService.getMessage();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
