package com.example.pos.service.route;

import com.example.pos.dto.RouteSetUpResponse;
import com.example.pos.network.ResponseData;
import org.springframework.stereotype.Service;

@Service
public class BusRouteService implements IBusRouteService {

    private final BusRouteServiceImpl busRouteService;

    public BusRouteService(BusRouteServiceImpl busRouteService){
        this.busRouteService = busRouteService;
    }

    @Override
    public ResponseData<RouteSetUpResponse> setUpBusRoutes(RouteSetUpResponse response){
        return BusRouteServiceImpl.setUpBusRoute(response);
    }


}
