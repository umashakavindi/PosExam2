package com.example.pos.controller.reservation;

import com.example.pos.constant.EndpointConstants;
import com.example.pos.dto.ReserveSeatsResponse;
import com.example.pos.network.ApiResponseWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointConstants.V1 + EndpointConstants.RESERVATIONS)
@Tag(
        name = "Reservations",
        description = "APIs for managing Reservation resources"
)

public interface IReservationController {

    @Operation(
            summary = "Set All Reservations",
            description = "Retrieves all available Reservation resources."
    )

    @PostMapping
    ResponseEntity<ApiResponseWrapper<ReserveSeatsResponse>> reserveSeats(@Valid @RequestBody ReserveSeatsResponse request);
}
