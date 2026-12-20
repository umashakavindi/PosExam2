package com.example.pos.controller.route;

import com.example.pos.dto.RouteSetUpResponse;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.route.IBusRouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BusRouteController implements IBusRouteController {

    @Autowired
    private IBusRouteService busRouteService;

    @Override
    public ResponseEntity<ApiResponseWrapper<RouteSetUpResponse>> setUpBusRoutes(RouteSetUpResponse request) {
        return NetworkUtils.wrap(busRouteService.setUpBusRoutes(request));
    }


}
