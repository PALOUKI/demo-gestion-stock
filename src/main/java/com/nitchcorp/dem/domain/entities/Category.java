package com.nitchcorp.dem.domain.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name="CATEGORIES")
@Getter
@Setter
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true)
    private UUID trackingId;

    @Column(length=100)
    private String name;

    @ManyToOne(fetch=FetchType.EAGER)
    private Product product;
}
