package org.example.borrow.service.client;

import org.example.borrow.service.response.BookResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Component
@FeignClient(name = "book-service")
public interface BookClient {

    @GetMapping("/book/{id}")
    BookResponse findBookById(@PathVariable("id") Long id);
}
