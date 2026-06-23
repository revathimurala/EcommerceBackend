package com.revathi.easyshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.Instant;
@Getter
@Setter
@Entity
@Table(name="PRODUCTS")
public class Product {

  @Id
  @Column(nullable = false)
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long productId;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false)
  private String description;

  @Column(nullable = false)
  private BigDecimal price;

  @Column(nullable = false)
  private int popularity;

  private String imageUrl;

  @Column(nullable = false)
  private Instant CreatedAt;

  @Column(nullable = false)
  private String CreatedBy;

  @ColumnDefault("NULL")
  private Instant updatedAt;

  @ColumnDefault("NULL")
  private String updatedBy;


}
