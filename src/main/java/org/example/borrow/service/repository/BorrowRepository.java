package org.example.borrow.service.repository;

import org.example.borrow.service.model.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BorrowRepository extends JpaRepository<Borrow, Long> {
    boolean existsByBookIdAndReturnedAtIsNull(Long bookId);

    Integer countByUserIdAndReturnedAtIsNull(Long aLong);

    Optional<Borrow> findBorrowByBookIdAndReturnedAtIsNull(Long bookId);
}
