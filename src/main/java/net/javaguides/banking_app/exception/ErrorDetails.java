package net.javaguides.banking_app.exception;

import net.javaguides.banking_app.dto.AccountDto;

import java.time.LocalDateTime;

public record ErrorDetails(LocalDateTime timestamp,
                           String message,
                           String details,
                           String errorCode){
}
