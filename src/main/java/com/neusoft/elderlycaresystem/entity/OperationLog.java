package com.neusoft.elderlycaresystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class OperationLog {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long customerId;
    private String logText;
    private LocalDateTime createTime;
    private String operator;
}