package com.example.J_Lab6_2.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "sellers")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(exclude = {"contactInfo", "stores"})
public class Seller {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false)
    private String firstname;

    @Column(nullable = false)
    private String lastname;

    private String patronymic;
    private String gender;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @OneToOne(mappedBy = "seller", cascade = CascadeType.ALL)
    private ContactInfo contactInfo;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(name = "seller_store",
            joinColumns = @JoinColumn(name = "seller_id"),
            inverseJoinColumns = @JoinColumn(name = "store_id"))
    private Set<Store> stores = new HashSet<>();

    public void setContactInfo(ContactInfo contactInfo) {
        this.contactInfo = contactInfo;
        this.contactInfo.setSeller(this);
    }
}