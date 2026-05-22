package com.storage.aspect;

import com.storage.entity.InventoryLog;
import com.storage.repository.InventoryLogRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Aspect
@Component
public class InventoryAspect {

    @Autowired
    private InventoryLogRepository logRepository;

    @Before("execution(* com.storage.service.InventoryService.deleteProduct(..)) && args(id, username, role)")
    public void checkAdminRole(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("User " + username + " is not authorized to delete products.");
        }
    }

    @AfterReturning(
            pointcut = "execution(* com.storage.service.InventoryService.stock*(..)) && args(sku, quantity, username)",
            returning = "result"
    )
    public void logInventoryChange(JoinPoint joinPoint, String sku, int quantity, String username, Object result) {
        String action = joinPoint.getSignature().getName();
        String detail = "Quantity changed: " + quantity;

        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction(action);
        log.setDetail(detail);

        logRepository.save(log);
        System.out.println("Logged: " + log.getUsername() + " performed " + action);
    }

    @Around("execution(* com.storage.service.InventoryService.inspectInventory(..))")
    public Object trackPerformance(ProceedingJoinPoint pjp) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = pjp.proceed();
        long endTime = System.currentTimeMillis();
        System.out.println("Method: " + pjp.getSignature().getName() +
                " took " + (endTime - startTime) + " ms");
        return result;
    }
}