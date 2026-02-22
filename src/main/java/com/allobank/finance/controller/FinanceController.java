package com.allobank.finance.controller;
import com.allobank.finance.service.InMemoryStore;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/finance/data")
@RequiredArgsConstructor
public class FinanceController {
    private final InMemoryStore store;
    @GetMapping("/{resourceType}")
    @ResponseBody
    public Object get(@PathVariable("resourceType") String resourceType) {
        return store.getData(resourceType);
    }
}
