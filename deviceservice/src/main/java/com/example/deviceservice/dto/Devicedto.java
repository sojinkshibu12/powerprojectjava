package com.example.deviceservice.dto;

import com.example.deviceservice.models.DeviceType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Devicedto {
  public Long id;
  public String name;
  public DeviceType type;
  public String Location;
  public long userid;
}
