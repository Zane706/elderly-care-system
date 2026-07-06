package com.neusoft.carecenter.controller;

import com.neusoft.carecenter.entity.Bed;
import com.neusoft.carecenter.entity.Customer;
import com.neusoft.carecenter.service.BedService;
import com.neusoft.carecenter.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bed")
public class BedController {
    @Autowired
    private BedService bedService;

    @Autowired
    private CustomerService customerService;

    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", bedService.list());
        return result;
    }

    @GetMapping("/list-with-customer")
    public Map<String, Object> listWithCustomer() {
        Map<String, Object> result = new HashMap<>();
        List<Bed> beds = bedService.list();
        List<Customer> liveCustomers = customerService.lambdaQuery()
                .eq(Customer::getStatus, "入住")
                .list();

        // Build a map: room+bedNum -> customer name
        Map<String, String> occupantMap = new HashMap<>();
        for (Customer c : liveCustomers) {
            if (c.getRoom() != null && c.getBed() != null) {
                occupantMap.put(c.getRoom() + "-" + c.getBed(), c.getName());
            }
        }

        List<Map<String, Object>> bedList = new ArrayList<>();
        for (Bed bed : beds) {
            Map<String, Object> item = new HashMap<>();
            item.put("id", bed.getId());
            item.put("room", bed.getRoom());
            item.put("bedNum", bed.getBedNum());
            item.put("status", bed.getStatus());
            String key = bed.getRoom() + "-" + bed.getBedNum();
            item.put("customerName", occupantMap.getOrDefault(key, ""));
            bedList.add(item);
        }

        result.put("success", true);
        result.put("data", bedList);
        return result;
    }

    @GetMapping("/free")
    public Map<String, Object> getFreeBed() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", bedService.lambdaQuery().eq(Bed::getStatus, "空闲").list());
        return result;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody Bed bed) {
        Map<String, Object> result = new HashMap<>();
        boolean saved = bedService.save(bed);
        result.put("success", saved);
        result.put("message", saved ? "添加成功" : "添加失败");
        return result;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody Bed bed) {
        Map<String, Object> result = new HashMap<>();
        boolean updated = bedService.updateById(bed);
        result.put("success", updated);
        result.put("message", updated ? "修改成功" : "修改失败");
        return result;
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean removed = bedService.removeById(id);
        result.put("success", removed);
        result.put("message", removed ? "删除成功" : "删除失败");
        return result;
    }
}