package com.neusoft.carecenter.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.carecenter.entity.Bed;
import com.neusoft.carecenter.entity.Customer;
import com.neusoft.carecenter.entity.OperationLog;
import com.neusoft.carecenter.mapper.CustomerMapper;
import com.neusoft.carecenter.service.BedService;
import com.neusoft.carecenter.service.CustomerService;
import com.neusoft.carecenter.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.io.Serializable;

import java.time.LocalDateTime;

@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer>
        implements CustomerService {

    @Autowired
    private BedService bedService;

    @Autowired
    private OperationLogService operationLogService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean save(Customer customer) {
        boolean result = super.save(customer);
        if (result && "入住".equals(customer.getStatus())
                && customer.getRoom() != null && customer.getBed() != null) {
            occupyBed(customer.getRoom(), customer.getBed());
            writeLog(customer.getId(), "客户「" + customer.getName() + "」办理入住，分配房间 " + customer.getRoom() + "-" + customer.getBed(), customer.getName());
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateById(Customer customer) {
        Customer old = getById(customer.getId());
        boolean result = super.updateById(customer);

        if (!result) return false;

        boolean roomChanged = (old.getRoom() != null && !old.getRoom().equals(customer.getRoom()))
                || (old.getBed() != null && !old.getBed().equals(customer.getBed()));

        if (roomChanged) {
            if (old.getRoom() != null && old.getBed() != null) {
                freeBed(old.getRoom(), old.getBed());
            }
            if (customer.getRoom() != null && customer.getBed() != null
                    && "入住".equals(customer.getStatus())) {
                occupyBed(customer.getRoom(), customer.getBed());
            }
            writeLog(customer.getId(), "客户「" + customer.getName() + "」更换房间，从 " + old.getRoom() + "-" + old.getBed()
                    + " 迁至 " + customer.getRoom() + "-" + customer.getBed(), customer.getName());
        } else if ("退住".equals(customer.getStatus()) && !"退住".equals(old.getStatus())) {
            if (customer.getRoom() != null && customer.getBed() != null) {
                freeBed(customer.getRoom(), customer.getBed());
            }
            writeLog(customer.getId(), "客户「" + customer.getName() + "」办理退住，释放房间 " + customer.getRoom() + "-" + customer.getBed(), customer.getName());
        } else if ("入住".equals(customer.getStatus()) && !"入住".equals(old.getStatus())
                && customer.getRoom() != null && customer.getBed() != null) {
            occupyBed(customer.getRoom(), customer.getBed());
            writeLog(customer.getId(), "客户「" + customer.getName() + "」恢复入住，房间 " + customer.getRoom() + "-" + customer.getBed(), customer.getName());
        }

        return true;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean removeById(Serializable id) {
        Customer customer = getById(id);
        if (customer != null && "入住".equals(customer.getStatus())) {
            if (customer.getRoom() != null && customer.getBed() != null) {
                freeBed(customer.getRoom(), customer.getBed());
            }
        }
        boolean result = super.removeById(id);
        if (result && customer != null) {
            writeLog(customer.getId(), "客户「" + customer.getName() + "」数据被删除", "系统");
        }
        return result;
    }

    private void occupyBed(String room, String bedNum) {
        Bed bed = bedService.lambdaQuery()
                .eq(Bed::getRoom, room)
                .eq(Bed::getBedNum, bedNum)
                .one();
        if (bed != null && !"占用".equals(bed.getStatus())) {
            bed.setStatus("占用");
            bedService.updateById(bed);
        }
    }

    private void freeBed(String room, String bedNum) {
        Bed bed = bedService.lambdaQuery()
                .eq(Bed::getRoom, room)
                .eq(Bed::getBedNum, bedNum)
                .one();
        if (bed != null) {
            bed.setStatus("空闲");
            bedService.updateById(bed);
        }
    }

    private void writeLog(Long customerId, String text, String operator) {
        OperationLog log = new OperationLog();
        log.setCustomerId(customerId);
        log.setLogText(text);
        log.setOperator(operator);
        log.setCreateTime(LocalDateTime.now());
        operationLogService.save(log);
    }
}