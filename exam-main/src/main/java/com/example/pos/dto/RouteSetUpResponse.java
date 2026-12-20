package com.example.pos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@Schema(
        name = "Bus Route",
        description = "Bus Route Response"
)
public class RouteSetUpResponse {

    public RouteSetUpResponse(){

    }

    public RouteSetUpResponse(Long id, String code, String origin, String destination, BigDecimal far_per_seat, Boolean active){

    }

}
