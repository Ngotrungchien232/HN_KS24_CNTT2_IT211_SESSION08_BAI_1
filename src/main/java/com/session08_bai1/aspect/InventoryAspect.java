package com.session08_bai1.aspect;

import com.session08_bai1.entity.InventoryLog;
import com.session08_bai1.repository.InventoryLogRepository;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Aspect
@Component
public class InventoryAspect {

    @Autowired
    private InventoryLogRepository inventoryLogRepository;

    @Before(value = "execution(* com.session08_bai1.service.ProductService.deleteProduct(..)) && args(id, username, role)", argNames = "id,username,role")
    public void checkSecurity(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("Bạn không có quyền thực hiện thao tác này. Chỉ ADMIN mới có quyền xóa sản phẩm.");
        }
    }

    @AfterReturning(value = "execution(* com.session08_bai1.service.ProductService.stockIn(..)) && args(sku, quantity, username, role)", argNames = "sku,quantity,username,role")
    public void logStockIn(String sku, Integer quantity, String username, String role) {
        saveLog(username, "STOCK_IN", quantity);
    }

    @AfterReturning(value = "execution(* com.session08_bai1.service.ProductService.stockOut(..)) && args(sku, quantity, username, role)", argNames = "sku,quantity,username,role")
    public void logStockOut(String sku, Integer quantity, String username, String role) {
        saveLog(username, "STOCK_OUT", quantity);
    }

    @Around("execution(* com.session08_bai1.service.ProductService.inspectInventory(..))")
    public Object trackPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long duration = System.currentTimeMillis() - start;
            System.out.println("Thời gian thực thi của hàm inspectInventory: " + duration + " ms");
        }
    }

    private void saveLog(String username, String action, Integer quantity) {
        LocalDateTime now = LocalDateTime.now();
        String detail = String.format("[%s] - User: %s performed %s successfully. Quantity changed: %d",
            now.toString(), username, action, quantity);

        InventoryLog log = new InventoryLog();
        log.setTimestamp(now);
        log.setUsername(username);
        log.setAction(action);
        log.setDetail(detail);

        inventoryLogRepository.save(log);
    }
}
