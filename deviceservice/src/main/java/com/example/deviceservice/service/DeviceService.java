package com.example.deviceservice.service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import com.example.deviceservice.dto.Devicedto;
import com.example.deviceservice.dto.find;
import com.example.deviceservice.models.Devices;
import com.example.deviceservice.dto.DeviceUtil;
import com.example.deviceservice.repo.DeviceRepository;

@Slf4j
@Service
public class DeviceService {
  @Autowired
  private DeviceUtil util;

  @Autowired
  private DeviceRepository repo;

  public Optional<Devicedto> CreateDevice(Devicedto device) {
    Devices newdevice = util.toDevices(device);
    Devicedto returndevice = util.toDto(repo.save(newdevice));

    return Optional.of(returndevice);
  }

  public List<Devicedto> Getalldevices(Long id) {
    List<Devices> alldevices = repo.findAllByUserid(id);
    List<Devicedto> dtolist = alldevices.stream()
        .map(util::toDto)
        .toList();

    return dtolist;
  }

  public Optional<Devicedto> findone(find deviceinfo) {
    Optional<Devices> device = repo.findByNameAndUserid(deviceinfo.getDevicename(), deviceinfo.getUserid());
    if (device.isPresent()) {
      Devicedto finddevice = util.toDto(device.get());
      return Optional.of(finddevice);
    }
    return Optional.empty();
  }

  public boolean deleteUser(find deviceinfo) {
    Optional<Devices> optionalDevice = repo.findByNameAndUserid(deviceinfo.getDevicename(), deviceinfo.getUserid());
    if (optionalDevice.isPresent()) {
      repo.delete(optionalDevice.get());
      return true;
    }
    return false;
  }
}
