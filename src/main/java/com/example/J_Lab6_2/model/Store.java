package com.example.J_Lab6_2.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "stores")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = {"sellers", "reviews"})
public class Store {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false)
    private String address;
    @ManyToMany(mappedBy = "stores", fetch = FetchType.LAZY)
    private Set<Seller> sellers = new HashSet<>();

    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Review> reviews = new HashSet<>();
}
