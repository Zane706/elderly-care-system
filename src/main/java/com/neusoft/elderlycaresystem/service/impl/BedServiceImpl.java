package com.neusoft.elderlycaresystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.elderlycaresystem.entity.Bed;
import com.neusoft.elderlycaresystem.mapper.BedMapper;
import com.neusoft.elderlycaresystem.service.BedService;
import org.springframework.stereotype.Service;

@Service
public class BedServiceImpl extends ServiceImpl<BedMapper, Bed> implements BedService {
}