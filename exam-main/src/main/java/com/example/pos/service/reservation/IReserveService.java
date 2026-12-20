package com.example.pos.service.reservation;

import com.example.pos.dto.ReserveSeatsResponse;
import com.example.pos.network.ResponseData;

public interface IReserveService {

    ResponseData<ReserveSeatsResponse> reserveSeats(ReserveSeatsResponse response);
}
