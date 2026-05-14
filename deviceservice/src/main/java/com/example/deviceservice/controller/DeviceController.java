package com.example.deviceservice.controller;

import java.util.Optional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.deviceservice.dto.Devicedto;
import com.example.deviceservice.dto.find;
import com.example.deviceservice.service.DeviceService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/devices")
public class DeviceController {
  @Autowired
  private DeviceService service;

  @PostMapping
  public ResponseEntity<Devicedto> CreateUsers(@RequestBody Devicedto device) {
    Optional<Devicedto> saved = service.CreateDevice(device);
    if (saved.isPresent()) {
      return ResponseEntity.status(HttpStatus.CREATED).body(saved.get());
    }
    return ResponseEntity.status(HttpStatus.BAD_GATEWAY).build();
  }

  @GetMapping("/{id}")
  public ResponseEntity<List<Devicedto>> findalldeviceofauser(@PathVariable Long id) {
    List<Devicedto> devices = service.Getalldevices(id);

    return ResponseEntity.status(HttpStatus.OK).body(devices);
  }

  @PostMapping("/getone")
  public ResponseEntity<Devicedto> findone(@RequestBody find deviceinfo) {
    Optional<Devicedto> device = service.findone(deviceinfo);
    if (device.isPresent()) {
      return ResponseEntity.status(HttpStatus.FOUND).body(device.get());
    }
    return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
  }

  @DeleteMapping
  public ResponseEntity<String> deleteone(@RequestBody find deviceinfo) {
    boolean isdeleted = service.deleteUser(deviceinfo);
    if (isdeleted) {
      return ResponseEntity.status(HttpStatus.OK).body("item deleted");
    }
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
  }
}
