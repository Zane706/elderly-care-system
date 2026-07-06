package com.neusoft.carecenter.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neusoft.carecenter.entity.Customer;
import com.neusoft.carecenter.entity.DietType;
import com.neusoft.carecenter.service.CustomerService;
import com.neusoft.carecenter.service.DietTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private DietTypeService dietTypeService;

    @GetMapping("/list")
    public Map<String, Object> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword) {
        Map<String, Object> result = new HashMap<>();
        Page<Customer> p = new Page<>(page, size);
        LambdaQueryWrapper<Customer> wrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like(Customer::getName, keyword)
                   .or().like(Customer::getRoom, keyword);
        }
        wrapper.orderByDesc(Customer::getId);
        Page<Customer> pageResult = customerService.page(p, wrapper);

        // 填充膳食分类名称
        Map<Long, String> dietNameMap = new HashMap<>();
        dietTypeService.list().forEach(dt -> dietNameMap.put(dt.getId(), dt.getName()));
        for (Customer c : pageResult.getRecords()) {
            if (c.getDietTypeId() != null) {
                c.setDietName(dietNameMap.get(c.getDietTypeId()));
            }
        }

        result.put("success", true);
        result.put("data", pageResult.getRecords());
        result.put("total", pageResult.getTotal());
        result.put("pages", pageResult.getPages());
        result.put("current", pageResult.getCurrent());
        return result;
    }

    @GetMapping("/all")
    public Map<String, Object> all() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", customerService.list());
        return result;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        Customer customer = customerService.getById(id);
        if (customer != null) {
            if (customer.getDietTypeId() != null) {
                DietType dt = dietTypeService.getById(customer.getDietTypeId());
                customer.setDietName(dt != null ? dt.getName() : null);
            }
            result.put("success", true);
            result.put("data", customer);
        } else {
            result.put("success", false);
            result.put("message", "客户不存在");
        }
        return result;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody Customer customer) {
        Map<String, Object> result = new HashMap<>();
        boolean saved = customerService.save(customer);
        result.put("success", saved);
        result.put("message", saved ? "添加成功" : "添加失败");
        return result;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody Customer customer) {
        Map<String, Object> result = new HashMap<>();
        boolean updated = customerService.updateById(customer);
        result.put("success", updated);
        result.put("message", updated ? "修改成功" : "修改失败");
        return result;
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean removed = customerService.removeById(id);
        result.put("success", removed);
        result.put("message", removed ? "删除成功" : "删除失败");
        return result;
    }
}