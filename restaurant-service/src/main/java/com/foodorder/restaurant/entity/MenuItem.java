package com.foodorder.restaurant.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "MENU_ITEM")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "menu_item_seq")
    @SequenceGenerator(name = "menu_item_seq", sequenceName = "MENU_ITEM_SEQ", allocationSize = 1)
    private Long id;

    @NotBlank(message = "Item name is required")
    @Column(name = "ITEM_NAME", nullable = false)
    private String itemName;

    @Column(name = "DESCRIPTION")
    private String description;

    @Positive(message = "Price must be positive")
    @Column(name = "PRICE", nullable = false)
    private Double price;

    @Column(name = "AVAILABLE")
    private Boolean available = true;

    @ManyToOne
    @JoinColumn(name = "RESTAURANT_ID")
    @JsonIgnore
    private Restaurant restaurant;
}
