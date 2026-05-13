package com.example.userservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Userdto {
    private Long id;
    private String name;
    private String email;
    private String address;
    private boolean alerting;
    private double threshold;

}
