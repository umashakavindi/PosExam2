package com.example.pos.service.bus;

import com.example.pos.dto.BusSetUpResponse;
import com.example.pos.network.ResponseData;

public interface IBusService {

    ResponseData<BusSetUpResponse> setUpBuses(BusSetUpResponse response);
}
