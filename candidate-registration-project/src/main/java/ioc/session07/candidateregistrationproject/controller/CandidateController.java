package ioc.session07.candidateregistrationproject.controller;

import ioc.session07.candidateregistrationproject.common.response.ApiResponse;
import ioc.session07.candidateregistrationproject.common.response.ErrorResponse;
import ioc.session07.candidateregistrationproject.dto.request.CandidateCreateDto;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("api/candidates")
public class CandidateController {

    @PostMapping
    public ResponseEntity<ApiResponse<CandidateCreateDto>> createCandidate(
            @Valid @RequestBody CandidateCreateDto createDto,
            BindingResult bindingResult
    ) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            for (FieldError error : bindingResult.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
            }

            ErrorResponse<Map<String, String>> errorResponse = new ErrorResponse<>(
                    errors,
                    "/candidates",
                    LocalDateTime.now()
            );

            ApiResponse<CandidateCreateDto> failResponse = new ApiResponse<>(
                    false,
                    "Dữ liệu không hợp lệ",
                    null,
                    errorResponse,
                    HttpStatus.BAD_REQUEST
            );

            return ResponseEntity.badRequest().body(failResponse);
        }

        ApiResponse<CandidateCreateDto> successResponse = new ApiResponse<>(
                true,
                "Đã tạo thành công 1 candidate",
                createDto,
                null,
                HttpStatus.CREATED
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(successResponse);
    }
}