package org.example.borrow.service.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.borrow.service.client.BookClient;
import org.example.borrow.service.client.PolicyClient;
import org.example.borrow.service.dto.OperationDTO;
import org.example.borrow.service.model.Borrow;
import org.example.borrow.service.repository.BorrowRepository;
import org.example.borrow.service.response.BorrowResponse;
import org.example.borrow.service.response.PolicyResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class BorrowService {

    private final PolicyClient policyClient;
    private final BookClient bookClient;
    private final BorrowRepository borrowRepository;

    public BorrowResponse borrowBook(OperationDTO operationDTO) {
        PolicyResponse borrowLimitPolicy = policyClient.findPolicyByKey("borrow-limit");
        PolicyResponse borrowDaysPolicy = policyClient.findPolicyByKey("borrow-days");

        // is book already borrowed
        if (borrowRepository.existsByBookIdAndReturnedAtIsNull(operationDTO.getBookId())) {
            throw new RuntimeException("Book is already borrowed");
        }

        // does user have outstanding number of books borrowed
        if (borrowRepository.countByUserIdAndReturnedAtIsNull(operationDTO.getUserId()) >= borrowLimitPolicy.getPolicyValue()) {
            throw new RuntimeException("User has reached the borrow limit");
        }

        // check if book exists
        bookClient.findBookById(operationDTO.getBookId());

        Borrow borrow = Borrow.builder()
                .bookId(operationDTO.getBookId())
                .userId(operationDTO.getUserId())
                .loanedAt(LocalDateTime.now())
                .returnIn(LocalDateTime.now().plusDays(borrowDaysPolicy.getPolicyValue()))
                .build();
        borrow = borrowRepository.save(borrow);
        return BorrowResponse.from(borrow);
    }

    public BorrowResponse returnBook(@Valid OperationDTO operationDTO) {
        Borrow borrow = borrowRepository.findBorrowByBookIdAndReturnedAtIsNull(operationDTO.getBookId())
                .orElseThrow(() -> new RuntimeException("Borrow record not found for book"));

        borrow.setReturnedAt(LocalDateTime.now());
        borrow = borrowRepository.save(borrow);

        return BorrowResponse.from(borrow);
    }
}
