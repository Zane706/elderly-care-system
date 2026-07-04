package com.neusoft.elderlycaresystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.elderlycaresystem.entity.Customer;
import com.neusoft.elderlycaresystem.mapper.CustomerMapper;
import com.neusoft.elderlycaresystem.service.CustomerService;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer>
        implements CustomerService {

}