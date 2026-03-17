package com.example.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SyncRequest {
    private String username;
    private String fileName;
    private String annotationId;
    private List<AnnotationDto> annotations;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AnnotationDto {
        private String id; // UUID
        private int pageNumber;
        private Double x;
        private Double y;
        private Double x1;
        private Double y1;
        private Double x2;
        private Double y2;
        private Double width;
        private Double height;
        private String color;
        private String type;
        private Double strokeWidth;
        private String comment;
        private String points;
        private String content;
    }
}
