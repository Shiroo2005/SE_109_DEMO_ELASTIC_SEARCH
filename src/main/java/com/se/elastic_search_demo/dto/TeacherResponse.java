package com.se.elastic_search_demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TeacherResponse {
    private String name;
    private String subject;
    private String city;
    private double score;
    private long percent;
}