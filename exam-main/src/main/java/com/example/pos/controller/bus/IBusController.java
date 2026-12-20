package com.example.pos.controller.bus;

import com.example.pos.constant.EndpointConstants;
import com.example.pos.dto.BusSetUpResponse;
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
@RequestMapping(EndpointConstants.V1 + EndpointConstants.BUSES)
@Tag(
        name = "Buses",
        description = "APIs for managing Bus resources"
)
public interface IBusController {

    @Operation(
            summary = "Set All Buses",
            description = "Retrieves all available Bus resources."
    )

    @PostMapping
    ResponseEntity<ApiResponseWrapper<BusSetUpResponse>> setUpBuses(@Valid @RequestBody BusSetUpResponse request);
}
