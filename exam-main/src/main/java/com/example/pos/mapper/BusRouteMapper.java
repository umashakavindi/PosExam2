package com.example.pos.mapper;

import com.example.pos.dto.RouteSetUpResponse;
import com.example.pos.entity.BusRoute;

public class BusRouteMapper {

    public RouteSetUpResponse toDto(BusRoute entity) {
        if (entity == null) {
            return null;
        }

        return new RouteSetUpResponse(
                entity.getId(),
                entity.getCode(),
                entity.getOrigin(),
                entity.getDestination(),
                entity.getFare_per_seat(),
                entity.getActive()
        );
    }

    public BusRoute toDao(RouteSetUpResponse dto) {
        if (dto == null) {
            return null;
        }

        BusRoute entity = new BusRoute();
        entity.setCode(dto.getCode());
        entity.setOrigin(dto.getOrigin());
        entity.setDestination(dto.getDestination());
        entity.setFare_per_seat(dto.getFare_per_seat());
        entity.setActive(dto.getActive());
        return entity;
    }

    public void updateDao(RouteSetUpResponse dto, BusRoute entity) {
        if (dto == null || entity == null) {
            return;
        }

        entity.getOrigin(dto.getOrigin());
        entity.setDestination(dto.getDestination());
        entity.setFare_per_seat(dto.getFare_per_seat());
        entity.setActive(dto.getActive());
    }
}
