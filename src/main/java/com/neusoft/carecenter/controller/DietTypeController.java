package com.neusoft.carecenter.controller;

import com.neusoft.carecenter.entity.DietType;
import com.neusoft.carecenter.service.DietTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/diet")
public class DietTypeController {
    @Autowired
    private DietTypeService dietTypeService;

    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", dietTypeService.lambdaQuery()
                .orderByAsc(DietType::getSortOrder)
                .orderByAsc(DietType::getId)
                .list());
        return result;
    }

    @PostMapping("/add")
    public Map<String, Object> add(@RequestBody DietType dietType) {
        Map<String, Object> result = new HashMap<>();
        boolean saved = dietTypeService.save(dietType);
        result.put("success", saved);
        result.put("message", saved ? "添加成功" : "添加失败");
        return result;
    }

    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody DietType dietType) {
        Map<String, Object> result = new HashMap<>();
        boolean updated = dietTypeService.updateById(dietType);
        result.put("success", updated);
        result.put("message", updated ? "修改成功" : "修改失败");
        return result;
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean removed = dietTypeService.removeById(id);
        result.put("success", removed);
        result.put("message", removed ? "删除成功" : "删除失败");
        return result;
    }
}