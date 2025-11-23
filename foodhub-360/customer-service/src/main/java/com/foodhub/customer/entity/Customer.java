package com.foodhub.customer.entity;

import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.*;
import com.foodhub.customer.enums.MembershipLevel;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)   
    @Column(name = "customer_id")
    private String customerId;
    

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    // @Convert(converter = com.foodhub.customer.security.EncryptionConverter.class)  // Temporarily disabled
    private String phone;

    @Column(nullable = false)
    private String passwordHash;

    @CreationTimestamp
    private LocalDateTime registrationDate;
    @Builder.Default
    private Integer loyaltyPoints = 0;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private MembershipLevel membershipLevel = MembershipLevel.BRONZE;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private com.foodhub.customer.enums.Role role = com.foodhub.customer.enums.Role.CUSTOMER;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @Builder.Default
    @Getter(AccessLevel.NONE)
    private List<CustomerAddress> addresses = new ArrayList<>();

    public Customer(String name, String email, String phone, String passwordHash) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.passwordHash = passwordHash;
        this.addresses = new ArrayList<>();
        this.loyaltyPoints = 0;
        this.membershipLevel = MembershipLevel.BRONZE;
        this.role = com.foodhub.customer.enums.Role.CUSTOMER;
    }
    
    // Ensure addresses list is always initialized (custom getter to prevent null)
    public List<CustomerAddress> getAddresses() {
        if (addresses == null) {
            addresses = new ArrayList<>();
        }
        return addresses;
    }
}