package com.example.pos.controller.bus;

import com.example.pos.dto.BusSetUpResponse;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.bus.IBusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BusController implements IBusController {
    @Autowired
    private IBusService busService;

    @Override
    public ResponseEntity<ApiResponseWrapper<BusSetUpResponse>> setUpBuses(BusSetUpResponse request) {
        return NetworkUtils.wrap(busService.setUpBuses(request));
    }
}
