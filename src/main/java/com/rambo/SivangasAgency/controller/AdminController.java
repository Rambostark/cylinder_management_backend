package com.rambo.SivangasAgency.controller;

import com.rambo.SivangasAgency.model.*;
import com.rambo.SivangasAgency.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/add_customer")
    public ResponseEntity<Response> addCustomer(@Valid @ModelAttribute Customer customer) throws InterruptedException {
        Thread.sleep(3000);
        return ResponseEntity.ok(adminService.addCustomer(customer));
    }

    @PostMapping("/add_stock")
    public ResponseEntity<Response> addStock(@ModelAttribute AddStock addStock) {
        return ResponseEntity.ok(adminService.addStock(addStock));
    }

    @PostMapping("/new_order")
    public ResponseEntity<Response> newOrder(@ModelAttribute NewOrder newOrder) {
        return ResponseEntity.ok(adminService.newOrder(newOrder));
    }

    @PostMapping("/you_gave")
    public ResponseEntity<Response> youGave(@ModelAttribute Collection collection) throws InterruptedException {
        Thread.sleep(3000);

        return ResponseEntity.ok(adminService.youGave(collection));
    }

    @PostMapping("/you_got")
    public ResponseEntity<Response> youGot(@ModelAttribute Collection collection) throws InterruptedException {
        Thread.sleep(3000);

        return ResponseEntity.ok(adminService.youGave(collection));
    }
    @GetMapping("/get_accounts")
    public ResponseEntity<GetAccounts> getAccounts(){
        return ResponseEntity.ok(adminService.getAccounts());
    }
    @GetMapping("/inventory")
    public ResponseEntity<Inventory> inventory(){
        return ResponseEntity.ok(adminService.inventory());
    }
    @GetMapping("/all_collection_report")
    public ResponseEntity<List<AllCollectionReport>> search(@RequestParam(required = false)  LocalDateTime startDate, @RequestParam(required = false)  LocalDateTime endDate){
        return ResponseEntity.ok(adminService.allCollectionReport(startDate,endDate));
    }
    @GetMapping("/all_inventory_report")
    public ResponseEntity<List<AllInventoryReport>> inventoryReport(@RequestParam(required = false)  LocalDateTime startDate, @RequestParam(required = false)  LocalDateTime endDate){
        return ResponseEntity.ok(adminService.allInventoryReport(startDate,endDate));
    }

    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleValidationExceptions(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }
}
