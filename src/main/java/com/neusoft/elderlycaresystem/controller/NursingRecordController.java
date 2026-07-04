package com.neusoft.elderlycaresystem.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neusoft.elderlycaresystem.entity.NursingRecord;
import com.neusoft.elderlycaresystem.service.NursingRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/nursing")
public class NursingRecordController {
    @Autowired
    private NursingRecordService nursingRecordService;

    @GetMapping("/list")
    public Map<String, Object> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long customerId) {
        Map<String, Object> result = new HashMap<>();
        Page<NursingRecord> p = new Page<>(page, size);
        LambdaQueryWrapper<NursingRecord> wrapper = new LambdaQueryWrapper<>();
        if (customerId != null) {
            wrapper.eq(NursingRecord::getCustomerId, customerId);
        }
        wrapper.orderByDesc(NursingRecord::getId);
        Page<NursingRecord> pageResult = nursingRecordService.page(p, wrapper);
        result.put("success", true);
        result.put("data", pageResult.getRecords());
        result.put("total", pageResult.getTotal());
        result.put("pages", pageResult.getPages());
        result.put("current", pageResult.getCurrent());
        return result;
    }

    @GetMapping("/all/{customerId}")
    public Map<String, Object> getByCustomerId(@PathVariable Long customerId) {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", nursingRecordService.lambdaQuery()
                .eq(NursingRecord::getCustomerId, customerId)
                .orderByDesc(NursingRecord::getId)
                .list());
        return result;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody NursingRecord record) {
        Map<String, Object> result = new HashMap<>();
        boolean saved = nursingRecordService.save(record);
        result.put("success", saved);
        result.put("message", saved ? "添加护理记录成功" : "添加失败");
        return result;
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean removed = nursingRecordService.removeById(id);
        result.put("success", removed);
        result.put("message", removed ? "删除成功" : "删除失败");
        return result;
    }
}
