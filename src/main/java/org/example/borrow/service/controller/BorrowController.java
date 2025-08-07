package org.example.borrow.service.controller;


import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.borrow.service.dto.OperationDTO;
import org.example.borrow.service.response.BorrowResponse;
import org.example.borrow.service.service.BorrowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class BorrowController {

    private final BorrowService borrowService;

    @Operation(
            summary = "Borrow a book",
            description = "Endpoint to borrow a book from the library"
    )
    @PostMapping
    public ResponseEntity<BorrowResponse> borrowBook(
            @RequestBody @Valid OperationDTO operationDTO
    ) {
        return ResponseEntity.ok(borrowService.borrowBook(operationDTO));
    }

    @Operation(
            summary = "Return a book",
            description = "Endpoint to return a borrowed book to the library"
    )
    @PostMapping("/return")
    public ResponseEntity<BorrowResponse> returnBook(
            @RequestBody @Valid OperationDTO operationDTO
    ) {
        return ResponseEntity.ok(borrowService.returnBook(operationDTO));
    }
}
