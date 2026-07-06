package com.neusoft.carecenter.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.carecenter.entity.SysUser;
import com.neusoft.carecenter.mapper.SysUserMapper;
import com.neusoft.carecenter.service.SysUserService;
import org.springframework.stereotype.Service;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
}