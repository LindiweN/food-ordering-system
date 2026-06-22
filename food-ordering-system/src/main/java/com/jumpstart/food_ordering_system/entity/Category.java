/**
 * The Category class represents a persistent data model mapped to the "category" table in the database.
 * Each instance of this class corresponds to a specific row within the database table,
 * allowing ORM (Object-Relational Mapping) via Hibernate.
 */


package com.jumpstart.food_ordering_system.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "category")

public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public Category() {
    }

    public Category(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private java.util.List<Menu> menus;

}
