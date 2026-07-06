package com.neusoft.carecenter.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.carecenter.entity.NursingRecord;
import com.neusoft.carecenter.mapper.NursingRecordMapper;
import com.neusoft.carecenter.service.NursingRecordService;
import org.springframework.stereotype.Service;

@Service
public class NursingRecordServiceImpl extends ServiceImpl<NursingRecordMapper, NursingRecord> implements NursingRecordService {
}