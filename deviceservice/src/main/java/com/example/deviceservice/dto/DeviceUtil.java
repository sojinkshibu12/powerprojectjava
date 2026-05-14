package com.example.deviceservice.dto;

import org.springframework.stereotype.Component;

import com.example.deviceservice.models.Devices;

@Component
public class DeviceUtil {

  public Devices toDevices(Devicedto device) {
    Devices newdevice = Devices.builder()
        .name(device.getName())
        .type(device.getType())
        .Location(device.getLocation())
        .userid(device.getUserid())
        .build();

    return newdevice;
  }

  public Devicedto toDto(Devices device) {
    Devicedto newdevice = Devicedto.builder()
        .id(device.getId())
        .name(device.getName())
        .type(device.getType())
        .Location(device.getLocation())
        .userid(device.getUserid())
        .build();

    return newdevice;
  }

}
