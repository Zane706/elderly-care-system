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
import java.util.stream.Collectors;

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

        Map<String, String> occupantMap = new HashMap<>();
        Map<String, String> healthMap = new HashMap<>();
        for (Customer c : liveCustomers) {
            if (c.getRoom() != null && c.getBed() != null) {
                occupantMap.put(c.getRoom() + "-" + c.getBed(), c.getName());
                healthMap.put(c.getRoom() + "-" + c.getBed(), c.getHealthStatus());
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
            item.put("healthStatus", healthMap.getOrDefault(key, ""));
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

    /**
     * 按房间分组统计
     */
    @GetMapping("/rooms")
    public Map<String, Object> rooms() {
        Map<String, Object> result = new HashMap<>();
        List<Bed> beds = bedService.list();
        Map<String, List<Bed>> roomMap = beds.stream().collect(Collectors.groupingBy(Bed::getRoom));

        List<Map<String, Object>> roomList = new ArrayList<>();
        for (Map.Entry<String, List<Bed>> entry : roomMap.entrySet()) {
            Map<String, Object> room = new HashMap<>();
            room.put("room", entry.getKey());
            room.put("total", entry.getValue().size());
            room.put("free", entry.getValue().stream().filter(b -> "空闲".equals(b.getStatus())).count());
            room.put("occupied", entry.getValue().stream().filter(b -> "占用".equals(b.getStatus())).count());
            roomList.add(room);
        }
        roomList.sort((a, b) -> a.get("room").toString().compareTo(b.get("room").toString()));

        result.put("success", true);
        result.put("data", roomList);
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

    /**
     * 删除单个床位（需检查是否被占用）
     */
    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        Bed bed = bedService.getById(id);
        if (bed == null) {
            result.put("success", false);
            result.put("message", "床位不存在");
            return result;
        }
        if ("占用".equals(bed.getStatus())) {
            Customer customer = customerService.lambdaQuery()
                    .eq(Customer::getStatus, "入住")
                    .eq(Customer::getRoom, bed.getRoom())
                    .eq(Customer::getBed, bed.getBedNum())
                    .one();
            String custName = customer != null ? customer.getName() : "未知";
            result.put("success", false);
            result.put("message", "该床位已被「" + custName + "」占用，不能删除");
            return result;
        }
        boolean removed = bedService.removeById(id);
        result.put("success", removed);
        result.put("message", removed ? "删除成功" : "删除失败");
        return result;
    }

    /**
     * 删除整个房间的所有床位（需检查是否有床位被占用）
     */
    @DeleteMapping("/room/{room}")
    public Map<String, Object> deleteRoom(@PathVariable String room) {
        Map<String, Object> result = new HashMap<>();
        List<Bed> beds = bedService.lambdaQuery().eq(Bed::getRoom, room).list();
        if (beds.isEmpty()) {
            result.put("success", false);
            result.put("message", "房间「" + room + "」不存在");
            return result;
        }
        List<Bed> occupied = beds.stream().filter(b -> "占用".equals(b.getStatus())).collect(Collectors.toList());
        if (!occupied.isEmpty()) {
            List<String> bedNums = occupied.stream().map(Bed::getBedNum).collect(Collectors.toList());
            result.put("success", false);
            result.put("message", "房间「" + room + "」中床位 " + String.join(", ", bedNums) + " 被占用，不能删除");
            return result;
        }
        boolean removed = bedService.remove(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Bed>().eq(Bed::getRoom, room));
        result.put("success", removed);
        result.put("message", removed ? "房间「" + room + "」及所有床位已删除" : "删除失败");
        return result;
    }
}