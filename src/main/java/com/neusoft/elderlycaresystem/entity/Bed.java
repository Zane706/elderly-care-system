package com.neusoft.elderlycaresystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Bed {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String room;
    private String bedNum;
    private String status;
    private LocalDateTime createTime;
}