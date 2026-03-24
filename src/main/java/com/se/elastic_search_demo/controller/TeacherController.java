package com.se.elastic_search_demo.controller;

import com.se.elastic_search_demo.dto.TeacherResponse;
import com.se.elastic_search_demo.entity.Teacher;
import com.se.elastic_search_demo.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService service;

    @GetMapping("/search")
    public List<TeacherResponse> search(@RequestParam String keyword) {
        return service.searchWithScore(keyword);
    }

    @PostMapping("/import")
    public void importTeachers(@RequestBody List<Teacher> teachers) {
        service.saveAll(teachers);
    }

    @GetMapping("/all")
    public List<Teacher> findAll() {
        return service.findAll();
    }
}