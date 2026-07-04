package com.neusoft.elderlycaresystem.controller;

import com.neusoft.elderlycaresystem.entity.Bed;
import com.neusoft.elderlycaresystem.service.BedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/bed")
public class BedController {
    @Autowired
    private BedService bedService;

    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", bedService.list());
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
