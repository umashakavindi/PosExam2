package com.example.pos.controller.reservation;

import com.example.pos.dto.BusSetUpResponse;
import com.example.pos.dto.ReserveSeatsResponse;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.bus.IBusService;
import com.example.pos.service.reservation.IReserveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReservationController implements IReservationController{

    @Autowired
    private IReserveService reserveService;

    @Override
    public ResponseEntity<ApiResponseWrapper<ReserveSeatsResponse>> reserveSeats(ReserveSeatsResponse request) {
        return NetworkUtils.wrap(reserveService.reserveSeats(request));
    }
}
