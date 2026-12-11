package com.customer.domain.entities;

import com.customer.domain.util.CustomerStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.util.Date;

@Entity
@Getter
@Setter
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "Username", nullable = false, unique = true)
    private String userName;

    @Column(name = "FirstName", nullable = false)
    private String firstName;

    @Column(name = "LastName", nullable = false)
    private String lastName;

    @Column(name = "Email", nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status", nullable = false, unique = true)
    private CustomerStatus status;

    @CreatedDate
    @Column(name = "CreatedDate", updatable = false)
    private Date createDate;

    @LastModifiedDate
    @Column(name = "LastModifiedDate")
    private Date lastModifiedDate;

}
