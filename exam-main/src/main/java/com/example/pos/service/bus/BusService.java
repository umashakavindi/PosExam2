package com.example.pos.service.bus;

import com.example.pos.dto.BusSetUpResponse;
import com.example.pos.network.ResponseData;

public class BusService implements IBusService {

    private final BusServiceImpl busService;

    public BusService(BusServiceImpl busService){
        this.busService = busService;
    }

    @Override
    public ResponseData<BusSetUpResponse> setUpBuses(BusSetUpResponse request) {
        return BusServiceImpl.setUpBuses(request);
    }
}
