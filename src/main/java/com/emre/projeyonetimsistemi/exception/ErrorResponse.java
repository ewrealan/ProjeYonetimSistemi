package com.emre.projeyonetimsistemi.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;  // ✅ DÜZELTME: Duplicate silindi
import lombok.Setter;

import java.time.LocalDateTime;  // ✅ DÜZELTME: LocalDate silindi

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
    private int statusCode;
    private String message;
    private LocalDateTime timestamp;
}
