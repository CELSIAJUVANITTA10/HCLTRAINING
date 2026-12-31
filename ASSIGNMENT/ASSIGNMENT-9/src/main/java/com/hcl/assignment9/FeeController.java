package com.hcl.assignment9;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/fees")
public class FeeController {

    private static final Logger log = LoggerFactory.getLogger(FeeController.class);

    @GetMapping("/calculate")
    public ResponseEntity<Map<String, Object>> calculate(
            @RequestParam int amount,
            @RequestParam(required = false) String parentEmail) {
        if (amount <= 0) {
            log.warn("Validation failed for fee calculation: amount={} parent={}",
                    amount, LogMasker.maskEmail(parentEmail));
            return ResponseEntity.badRequest().body(Map.of("error", "Amount must be positive"));
        }
        if (amount > 1_000_000) {
            log.error("Service failure: amount={} exceeds processing limit for parent={}",
                    amount, LogMasker.maskEmail(parentEmail));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Fee calculation service limit exceeded"));
        }
        log.info("Calculated fee amount={} parent={}", amount, LogMasker.maskEmail(parentEmail));
        return ResponseEntity.ok(Map.of("amount", amount, "status", "OK"));
    }
}
