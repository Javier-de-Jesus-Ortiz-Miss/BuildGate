package com.javierortiz.buildgate.buildgate.features.accesscode.infrastructure.controllers;

import com.javierortiz.buildgate.buildgate.features.accesscode.application.dto.*;
import com.javierortiz.buildgate.buildgate.features.accesscode.application.usecases.*;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.model.AccessCode;
import com.javierortiz.buildgate.buildgate.shared.exceptions.AccessCodeNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accesscodes")
@RequiredArgsConstructor
public class AccessCodeController {

    private final CreateAccessCodeUseCase createUseCase;
    private final GetAccessCodeUseCase getUseCase;
    private final VerifyAccessCodeUseCase verifyUseCase;

    @PostMapping
    public AccessCodeResponse create(@Valid @RequestBody CreateAccessCodeRequest request) {
        var code = createUseCase.execute(request);
        return toResponse(code);
    }

    @GetMapping("/{qrCode}")
    public AccessCodeResponse get(@PathVariable String qrCode) {
        var code = getUseCase.execute(qrCode)
                .orElseThrow(() -> new AccessCodeNotFoundException("Access code not found"));
        return toResponse(code);
    }

    @PostMapping("/verify/{qrCode}")
    public AccessCodeResponse verify(@PathVariable String qrCode) {
        var code = verifyUseCase.execute(qrCode);
        return toResponse(code);
    }

    private AccessCodeResponse toResponse(AccessCode code) {
        return new AccessCodeResponse(
                code.getId().getValue(),
                code.getUserId(),
                code.getBuildingId(),
                code.getCode().getValue(),
                code.getCreatedAt(),
                code.getExpiresAt(),
                code.isUsed()
        );
    }
}


