package com.neusoft.elderlycaresystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.elderlycaresystem.entity.NursingRecord;
import com.neusoft.elderlycaresystem.mapper.NursingRecordMapper;
import com.neusoft.elderlycaresystem.service.NursingRecordService;
import org.springframework.stereotype.Service;

@Service
public class NursingRecordServiceImpl extends ServiceImpl<NursingRecordMapper, NursingRecord> implements NursingRecordService {
}