package com.example.deviceservice.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.deviceservice.models.Devices;

public interface DeviceRepository extends JpaRepository<Devices, Long> {
  public Optional<Devices> findByNameAndUserid(String name, Long userid);

  public List<Devices> findAllByUserid(Long id);
}
