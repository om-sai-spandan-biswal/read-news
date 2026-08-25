package com.readnews.backend.notification.entity;

import com.readnews.backend.notification.enums.DevicePlatform;
import com.readnews.backend.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name = "devices",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_device_fcm_token",
                        columnNames = "fcm_token"
                )
        }
)
public class Device extends BaseEntity {

    @Column(name = "fcm_token", nullable = false, length = 500)
    private String fcmToken;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private DevicePlatform platform;

    @Column(nullable = false)
    private boolean active = true;
}
