package org.example.borrow.service.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.borrow.service.model.Borrow;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class BorrowResponse {

    private Long id;
    private Long bookId;
    private Long userId;
    private LocalDateTime loanedAt;
    private LocalDateTime returnIn;
    private LocalDateTime returnedAt;

    public static BorrowResponse from(Borrow borrow) {
        return new BorrowResponse(
                borrow.getId(),
                borrow.getBookId(),
                borrow.getUserId(),
                borrow.getLoanedAt(),
                borrow.getReturnIn(),
                borrow.getReturnedAt()
        );
    }
}
