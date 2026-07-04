package com.neusoft.elderlycaresystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class Customer {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private Integer age;

    private String room;

    private String bed;

    private String level;

    private String status;

    private String bedState;

    private String contact;

    private String diet;
}