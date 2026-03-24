package com.se.elastic_search_demo.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(indexName = "teachers")
public class Teacher {

    @Id
    private String id;

    @Field(type = FieldType.Text)   // 🔥 BẮT BUỘC
    private String name;

    @Field(type = FieldType.Text)
    private String subject;

    @Field(type = FieldType.Keyword) // filter tốt hơn
    private String city;
}