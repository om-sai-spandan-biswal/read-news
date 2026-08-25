package com.readnews.backend.notification.repository;

import com.readnews.backend.notification.entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<Device, Long> {
}