package com.example.auth.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "annotation_transaction")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnnotationTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Long transactionId;

    @Column(name = "annotation_uuid", length = 100)
    private String annotationUuid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "annotation_id", nullable = false)
    private KjpdfAnnotation annotation;

    @Column(name = "page_number")
    private Integer pageNumber;

    @Column(name = "x")
    private Double x;

    @Column(name = "y")
    private Double y;

    @Column(name = "x1")
    private Double x1;

    @Column(name = "y1")
    private Double y1;

    @Column(name = "x2")
    private Double x2;

    @Column(name = "y2")
    private Double y2;

    @Column(name = "width")
    private Double width;

    @Column(name = "height")
    private Double height;

    @Column(name = "color", length = 20)
    private String color;

    @Column(name = "type", length = 50)
    private String type;

    @Column(name = "stroke_width")
    private Double strokeWidth;

    @Column(name = "comment", columnDefinition = "TEXT")
    private String comment;

    @Column(name = "points", columnDefinition = "TEXT")
    private String points;

    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
