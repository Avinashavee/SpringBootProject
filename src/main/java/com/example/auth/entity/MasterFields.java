package com.example.auth.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "master_fields")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MasterFields {

    @Id
    @Column(length = 100)
    private String mid;

    @Column(name = "mac_address", length = 17)
    private String macAddress;

    @Column(length = 50)
    private String os;

    @Column(name = "installation_date")
    private LocalDate installationDate;
}
