package com.neusoft.carecenter.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.carecenter.entity.DietType;
import com.neusoft.carecenter.mapper.DietTypeMapper;
import com.neusoft.carecenter.service.DietTypeService;
import org.springframework.stereotype.Service;

@Service
public class DietTypeServiceImpl extends ServiceImpl<DietTypeMapper, DietType> implements DietTypeService {
}