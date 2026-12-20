package com.example.pos.service.reservation;

import com.example.pos.dto.ReserveSeatsResponse;
import com.example.pos.network.ResponseData;

public class ReserveService implements IReserveService{

    private final ReserveServiceImpl reserveService;

    public ReserveService(ReserveServiceImpl reserveService){
        this.reserveService = reserveService;
    }

    @Override
    public ResponseData<ReserveSeatsResponse> reserveSeats(ReserveSeatsResponse request) {
        return ReserveServiceImpl.reserveSeats(request);
    }
}
