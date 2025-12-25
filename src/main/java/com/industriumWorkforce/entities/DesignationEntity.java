package com.industriumWorkforce.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "designation")
public class DesignationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "designation_id")
    private Long designationId;

    @Column(name = "designation_code", unique = true, length = 20)
    private String designationCode;

    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Column(name = "level")
    private Integer level;

    @Column(name = "active")
    private Boolean active = true;
}

