package com.example.pos.controller.route;

import com.example.pos.constant.EndpointConstants;
import com.example.pos.dto.RouteSetUpResponse;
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
@RequestMapping(EndpointConstants.V1 + EndpointConstants.ROUTES)
@Tag(
        name = "Route",
        description = "APIs for managing Route resources"
)
public interface IBusRouteController {

    @Operation(
            summary = "Set All Routes",
            description = "Retrieves all available Route resources."
    )

    @PostMapping
    ResponseEntity<ApiResponseWrapper<RouteSetUpResponse>> setUpBusRoutes(@Valid @RequestBody RouteSetUpResponse request);
}
