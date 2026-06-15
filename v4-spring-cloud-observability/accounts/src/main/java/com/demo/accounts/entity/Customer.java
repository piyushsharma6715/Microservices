package com.demo.accounts.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Customer extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="customer_id")                  // redundant line (mentioned for reference)
    private Long customerId;

    private String name;

    private String email;

    private String mobileNumber;
}
