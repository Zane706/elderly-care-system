package com.neusoft.carecenter.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class DietType {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String description;
    private String suitableFor;
    private Integer sortOrder;
    private LocalDateTime createTime;
}