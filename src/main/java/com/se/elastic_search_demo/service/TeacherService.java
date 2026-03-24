package com.se.elastic_search_demo.service;

import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import co.elastic.clients.elasticsearch._types.query_dsl.MatchQuery;
import co.elastic.clients.elasticsearch._types.query_dsl.TextQueryType;
import com.se.elastic_search_demo.dto.TeacherResponse;
import com.se.elastic_search_demo.entity.Teacher;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final ElasticsearchOperations operations;
    private final ObjectMapper objectMapper;
    private final ResourceLoader resourceLoader;

    public void importFromJson(String filePath) {
        try {
            Resource resource = resourceLoader.getResource("classpath:" + filePath);
            InputStream inputStream = resource.getInputStream();
            List<Teacher> teachers = objectMapper.readValue(inputStream, new TypeReference<List<Teacher>>() {});
            for (Teacher teacher : teachers) {
                operations.save(teacher);
            }
            System.out.println("Imported " + teachers.size() + " teachers from " + filePath);
        } catch (IOException e) {
            System.err.println("Failed to import teachers: " + e.getMessage());
        }
    }

    public void saveAll(List<Teacher> teachers) {
        operations.save(teachers);
        operations.indexOps(Teacher.class).refresh();
    }

    public List<Teacher> findAll() {
        return operations.search(NativeQuery.builder().withQuery(q -> q.matchAll(m -> m)).build(), Teacher.class)
                .stream()
                .map(hit -> hit.getContent())
                .toList();
    }

    public List<TeacherResponse> searchWithScore(String keyword) {

        NativeQuery query = NativeQuery.builder()
                .withQuery(q -> q
                        .multiMatch(m -> m
                                .query(keyword)
                                .type(TextQueryType.PhrasePrefix)
                                .fields("name^3", "subject^2", "city")
                        )
                )
                .build();
        SearchHits<Teacher> hits = operations.search(query, Teacher.class);

        double maxScore = hits.getMaxScore();

        return hits.getSearchHits().stream()
                .map(hit -> {
                    double percent = (hit.getScore() / maxScore) * 100;

                    return new TeacherResponse(
                            hit.getContent().getName(),
                            hit.getContent().getSubject(),
                            hit.getContent().getCity(),
                            hit.getScore(),
                            Math.round(percent)
                    );
                })
                .collect(Collectors.toList());
    }


}