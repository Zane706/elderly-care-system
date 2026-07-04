package com.neusoft.elderlycaresystem.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neusoft.elderlycaresystem.entity.OperationLog;
import com.neusoft.elderlycaresystem.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/log")
public class OperationLogController {
    @Autowired
    private OperationLogService logService;

    @GetMapping("/list")
    public Map<String, Object> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "15") int size) {
        Map<String, Object> result = new HashMap<>();
        Page<OperationLog> p = new Page<>(page, size);
        LambdaQueryWrapper<OperationLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(OperationLog::getId);
        Page<OperationLog> pageResult = logService.page(p, wrapper);
        result.put("success", true);
        result.put("data", pageResult.getRecords());
        result.put("total", pageResult.getTotal());
        result.put("pages", pageResult.getPages());
        result.put("current", pageResult.getCurrent());
        return result;
    }

    @GetMapping("/recent")
    public Map<String, Object> recent() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", logService.lambdaQuery()
                .orderByDesc(OperationLog::getId)
                .last("limit 10")
                .list());
        return result;
    }
}
