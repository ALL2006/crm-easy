package com.easy.crm.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.easy.crm.entity.Customer;
import com.easy.crm.service.CustomerService;
import com.easy.crm.utils.Result;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @Resource
    private CustomerService customerService;

    @GetMapping("/page")
    public Result<IPage<Customer>> getCustomerPage(
            @RequestParam(defaultValue = "1") Integer pageNo,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer customerType,
            @RequestParam(required = false) Integer sourceChannel,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Integer gradeId,
            @RequestParam(required = false) Integer tagId) {
        return Result.success(customerService.getCustomerPage(pageNo, pageSize, keyword,
                customerType, sourceChannel, status, gradeId, tagId));
    }

    @GetMapping("/{id}")
    public Result<Customer> getCustomerById(@PathVariable Integer id) {
        return Result.success(customerService.getCustomerById(id));
    }

    @PostMapping
    public Result<?> saveCustomer(@RequestBody Customer customer) {
        Integer userId = (Integer) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        customer.setOwnerId(userId);
        return Result.success(customerService.saveCustomer(customer));
    }

    @PutMapping
    public Result<?> updateCustomer(@RequestBody Customer customer) {
        return Result.success(customerService.saveCustomer(customer));
    }

    @DeleteMapping("/{id}")
    public Result<?> deleteCustomer(@PathVariable Integer id) {
        return Result.success(customerService.deleteCustomer(id));
    }
}
