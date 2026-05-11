package com.example.J_Lab6_2.model;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "contact_info")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = "seller")
public class ContactInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;
    private String email;
    private String phone;
    private String address;

    @OneToOne
    @JoinColumn(name = "seller_id")
    private Seller seller;
}