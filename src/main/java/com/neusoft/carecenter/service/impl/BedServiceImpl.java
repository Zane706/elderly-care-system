package com.neusoft.carecenter.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.carecenter.entity.Bed;
import com.neusoft.carecenter.mapper.BedMapper;
import com.neusoft.carecenter.service.BedService;
import org.springframework.stereotype.Service;

@Service
public class BedServiceImpl extends ServiceImpl<BedMapper, Bed> implements BedService {
}