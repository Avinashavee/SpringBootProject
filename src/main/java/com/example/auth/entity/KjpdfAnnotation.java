package com.example.auth.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "kjpdf_annotation")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KjpdfAnnotation {

    @Id
    @Column(name = "annotation_id", length = 200)
    private String annotationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserMaster user;

    @Column(name = "sdms_file_name", length = 255)
    private String sdmsFileName;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
