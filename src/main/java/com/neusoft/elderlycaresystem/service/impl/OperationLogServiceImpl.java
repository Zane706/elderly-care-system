package com.neusoft.elderlycaresystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.elderlycaresystem.entity.OperationLog;
import com.neusoft.elderlycaresystem.mapper.OperationLogMapper;
import com.neusoft.elderlycaresystem.service.OperationLogService;
import org.springframework.stereotype.Service;

@Service
public class OperationLogServiceImpl extends ServiceImpl<OperationLogMapper, OperationLog> implements OperationLogService {
}