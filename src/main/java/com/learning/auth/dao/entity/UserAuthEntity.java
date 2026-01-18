package com.learning.auth.dao.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.learning.common.domain.BaseEntity;
import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
/*
 * @see java.lang.Object#toString()
 */
@Builder
@Entity
@Table(name = "user_auth")
public class UserAuthEntity extends BaseEntity {

    @Id
    @Column(name = "user_id")
    private String userId;

    @Column(unique = true, name = "phone_number")
    @Nonnull
    private String phoneNumber;

    private String name;

    private String email;

    private LocalDateTime loggedIn;

    @JsonProperty("is_active")
    private boolean active;

    @Column(name = "created_by",nullable = false, updatable = false)
    private String createdBy;
}
