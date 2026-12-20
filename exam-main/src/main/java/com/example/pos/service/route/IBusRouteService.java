package com.example.pos.service.route;

import com.example.pos.dto.RouteSetUpResponse;
import com.example.pos.network.ResponseData;

public interface IBusRouteService {

    ResponseData<RouteSetUpResponse> setUpBusRoutes(RouteSetUpResponse response);
}
