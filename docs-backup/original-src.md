# 原项目源代码备份

## 项目结构概览

```
elderly-care-system/
├── pom.xml                          # Spring Boot 3.2 + MyBatis-Plus 3.5.7
├── unknown                          # 无关文件（淘宝缓存页）
├── elderly-care-system.iml
├── src/
│   └── main/
│       ├── java/com/neusoft/elderlycaresystem/
│       │   ├── ElderlyCareSystemApplication.java    # 启动类 + MyBatis-Plus分页插件
│       │   ├── controller/                          # 控制器层
│       │   │   ├── IndexController.java             # 首页仪表盘（Thymeleaf）
│       │   │   ├── CustomerController.java          # 客户 CRUD（REST）
│       │   │   ├── BedController.java               # 床位查询（REST）
│       │   │   ├── NursingRecordController.java     # 护理记录（REST）
│       │   │   ├── OperationLogController.java      # 操作日志（REST）
│       │   │   └── SysUserController.java           # 用户登录（REST）
│       │   ├── entity/                              # 实体层
│       │   ├── mapper/                              # Mapper 接口
│       │   ├── service/                             # 服务接口
│       │   └── service/impl/                        # 服务实现
│       └── resources/
│           ├── application.properties               # 数据库配置
│           ├── customer-test.http                   # HTTP 测试请求
│           └── templates/
│               └── index.html                       # 唯一 Thymeleaf 页面
```

## 功能说明

- 模块：客户、床位、护理记录、操作日志、系统用户
- 前端：一个单页 index.html，有统计卡片、当前业务状态表、近几日日志
- 侧边栏菜单为静态占位，无页面跳转功能
- 登录：仅有 REST API，无登录页面和会话管理
- 无分页、无前端交互（AJAX）
- 技术栈：Spring Boot 3.2 + MyBatis-Plus + Thymeleaf + MySQL
---

> 备份日期: 2026-07-02

> 本项目为 Spring Boot 养老院管理系统（静态版本）



---

## src\main\java\com\neusoft\elderlycaresystem\controller\BedController.java

``java

package com.neusoft.elderlycaresystem.controller;

import com.neusoft.elderlycaresystem.entity.Bed;
import com.neusoft.elderlycaresystem.service.BedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/bed")
public class BedController {
    @Autowired
    private BedService bedService;

    // 鏌ヨ鎵€鏈夌┖闂插簥浣嶏紙鍏ヤ綇閫夊簥鐢級
    @GetMapping("/free")
    public List<Bed> getFreeBed(){
        return bedService.lambdaQuery().eq(Bed::getStatus,"绌洪棽").list();
    }
    // 鏌ヨ鍏ㄩ儴搴婁綅
    @GetMapping("/list")
    public List<Bed> getAllBed(){
        return bedService.list();
    }
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\controller\CustomerController.java

``java

package com.neusoft.elderlycaresystem.controller;

import com.neusoft.elderlycaresystem.entity.Customer;
import com.neusoft.elderlycaresystem.mapper.CustomerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    // 鎸夋暀绋嬭姹傦細娉ㄥ叆 Mapper
    @Autowired
    private CustomerMapper customerMapper;

    // 娴嬭瘯鎻掑叆鎺ュ彛锛堢涓夋鏂板鐨勪唬鐮侊級
    @GetMapping("/test")
    public String test() {
        Customer customer = new Customer();
        customer.setName("寮犱笁");
        customer.setAge(80);
        customer.setRoom("301");
        customer.setBed("01");
        customer.setLevel("涓€绾ф姢鐞?);
        customer.setStatus("鍏ヤ綇");
        customer.setBedState("宸插崰");
        customer.setContact("13800138000");
        customer.setDiet("鏅€氶ギ椋?);

        customerMapper.insert(customer);
        return "success";
    }

    // 1. 鏌ヨ鍏ㄩ儴
    @GetMapping("/list")
    public List<Customer> listAll() {
        return customerMapper.selectList(null);
    }

    // 2. 鏍规嵁ID鏌ュ崟涓?
    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id) {
        return customerMapper.selectById(id);
    }

    // 3. 鏂板
    @PostMapping("/add")
    public String add(@RequestBody Customer customer) {
        int rows = customerMapper.insert(customer);
        return rows > 0 ? "鏂板鎴愬姛" : "鏂板澶辫触";
    }

    // 4. 淇敼
    @PutMapping("/update")
    public String update(@RequestBody Customer customer) {
        int rows = customerMapper.updateById(customer);
        return rows > 0 ? "淇敼鎴愬姛" : "淇敼澶辫触";
    }

    // 5. 鍒犻櫎
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        int rows = customerMapper.deleteById(id);
        return rows > 0 ? "鍒犻櫎鎴愬姛" : "鍒犻櫎澶辫触";
    }
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\controller\IndexController.java

``java

package com.neusoft.elderlycaresystem.controller;

import com.neusoft.elderlycaresystem.entity.Bed;
import com.neusoft.elderlycaresystem.entity.Customer;
import com.neusoft.elderlycaresystem.entity.NursingRecord;
import com.neusoft.elderlycaresystem.entity.OperationLog;
import com.neusoft.elderlycaresystem.service.BedService;
import com.neusoft.elderlycaresystem.service.CustomerService;
import com.neusoft.elderlycaresystem.service.NursingRecordService;
import com.neusoft.elderlycaresystem.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class IndexController {

    @Autowired
    private OperationLogService logService;
    @Autowired
    private BedService bedService;
    @Autowired
    private CustomerService customerService;
    @Autowired
    private NursingRecordService nursingRecordService;

    @GetMapping("/")
    public String index(Model model) {
        // 1. 鍏ㄩ儴鎿嶄綔鏃ュ織锛堝彸渚ц繎鏈熸棩蹇楋級
        List<OperationLog> logList = logService.list();
        model.addAttribute("logList", logList);

        // 2. 绌洪棽搴婁綅鏁伴噺
        long freeBedCount = bedService.lambdaQuery()
                .eq(Bed::getStatus, "绌洪棽")
                .count();
        model.addAttribute("freeBedCount", freeBedCount);

        // 3. 鍦ㄤ綇瀹㈡埛鏁伴噺 status=鍏ヤ綇
        long liveCustomerCount = customerService.lambdaQuery()
                .eq(Customer::getStatus, "鍏ヤ綇")
                .count();
        model.addAttribute("liveCustomerCount", liveCustomerCount);

        // 4. 鎶ょ悊璁板綍鎬绘潯鏁?
        long nursingTotal = nursingRecordService.count();
        model.addAttribute("nursingTotal", nursingTotal);

        // 5. 鍙栫涓€鏉″湪浣忓鎴凤紝鐢ㄤ簬椤甸潰銆愬綋鍓嶄笟鍔＄姸鎬併€戝睍绀?
        Customer liveCustomer = customerService.lambdaQuery()
                .eq(Customer::getStatus, "鍏ヤ綇")
                .last("limit 1")
                .one();
        model.addAttribute("currCust", liveCustomer);

        return "index";
    }
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\controller\NursingRecordController.java

``java

package com.neusoft.elderlycaresystem.controller;

import com.neusoft.elderlycaresystem.entity.NursingRecord;
import com.neusoft.elderlycaresystem.service.NursingRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/nursing")
public class NursingRecordController {
    @Autowired
    private NursingRecordService nursingRecordService;

    // 鏍规嵁瀹㈡埛id鏌ヨ鎶ょ悊璁板綍
    @GetMapping("/list/{customerId}")
    public List<NursingRecord> getByCustomerId(@PathVariable Long customerId){
        return nursingRecordService.lambdaQuery()
                .eq(NursingRecord::getCustomerId, customerId)
                .list();
    }

    // 鏂板鎶ょ悊璁板綍
    @PostMapping("/add")
    public String add(@RequestBody NursingRecord record){
        nursingRecordService.save(record);
        return "鏂板鎶ょ悊璁板綍鎴愬姛";
    }
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\controller\OperationLogController.java

``java

package com.neusoft.elderlycaresystem.controller;

import com.neusoft.elderlycaresystem.entity.OperationLog;
import com.neusoft.elderlycaresystem.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/log")
public class OperationLogController {
    @Autowired
    private OperationLogService logService;

    // 鏌ヨ鍏ㄩ儴鏃ュ織锛堥椤靛睍绀猴級
    @GetMapping("/list")
    public List<OperationLog> allLog(){
        return logService.list();
    }
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\controller\SysUserController.java

``java

package com.neusoft.elderlycaresystem.controller;

import com.neusoft.elderlycaresystem.entity.SysUser;
import com.neusoft.elderlycaresystem.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class SysUserController {
    @Autowired
    private SysUserService userService;

    // 绠€鏄撶櫥褰曟帴鍙?
    @PostMapping("/login")
    public String login(@RequestBody SysUser loginUser){
        SysUser dbUser = userService.lambdaQuery()
                .eq(SysUser::getUsername, loginUser.getUsername())
                .eq(SysUser::getPassword, loginUser.getPassword())
                .one();
        if(dbUser != null){
            return "鐧诲綍鎴愬姛锛岃鑹诧細" + dbUser.getRole();
        }
        return "璐﹀彿鎴栧瘑鐮侀敊璇?;
    }
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\entity\Bed.java

``java

package com.neusoft.elderlycaresystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Bed {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String room;
    private String bedNum;
    private String status;
    private LocalDateTime createTime;
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\entity\Customer.java

``java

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
``

---

## src\main\java\com\neusoft\elderlycaresystem\entity\NursingRecord.java

``java

package com.neusoft.elderlycaresystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class NursingRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long customerId;
    private String content;
    private LocalDateTime createTime;
    private String operator;
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\entity\OperationLog.java

``java

package com.neusoft.elderlycaresystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class OperationLog {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long customerId;
    private String logText;
    private LocalDateTime createTime;
    private String operator;
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\entity\SysUser.java

``java

package com.neusoft.elderlycaresystem.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SysUser {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String username;
    private String password;
    private String name;
    private String role;
    private LocalDateTime createTime;
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\mapper\BedMapper.java

``java

package com.neusoft.elderlycaresystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.elderlycaresystem.entity.Bed;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BedMapper extends BaseMapper<Bed> {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\mapper\CustomerMapper.java

``java

package com.neusoft.elderlycaresystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.elderlycaresystem.entity.Customer;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CustomerMapper extends BaseMapper<Customer> {

}
``

---

## src\main\java\com\neusoft\elderlycaresystem\mapper\NursingRecordMapper.java

``java

package com.neusoft.elderlycaresystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.elderlycaresystem.entity.NursingRecord;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NursingRecordMapper extends BaseMapper<NursingRecord> {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\mapper\OperationLogMapper.java

``java

package com.neusoft.elderlycaresystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.elderlycaresystem.entity.OperationLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OperationLogMapper extends BaseMapper<OperationLog> {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\mapper\SysUserMapper.java

``java

package com.neusoft.elderlycaresystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.elderlycaresystem.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\service\impl\BedServiceImpl.java

``java

package com.neusoft.elderlycaresystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.elderlycaresystem.entity.Bed;
import com.neusoft.elderlycaresystem.mapper.BedMapper;
import com.neusoft.elderlycaresystem.service.BedService;
import org.springframework.stereotype.Service;

@Service
public class BedServiceImpl extends ServiceImpl<BedMapper, Bed> implements BedService {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\service\impl\CustomerServiceImpl.java

``java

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
``

---

## src\main\java\com\neusoft\elderlycaresystem\service\impl\NursingRecordServiceImpl.java

``java

package com.neusoft.elderlycaresystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.elderlycaresystem.entity.NursingRecord;
import com.neusoft.elderlycaresystem.mapper.NursingRecordMapper;
import com.neusoft.elderlycaresystem.service.NursingRecordService;
import org.springframework.stereotype.Service;

@Service
public class NursingRecordServiceImpl extends ServiceImpl<NursingRecordMapper, NursingRecord> implements NursingRecordService {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\service\impl\OperationLogServiceImpl.java

``java

package com.neusoft.elderlycaresystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.elderlycaresystem.entity.OperationLog;
import com.neusoft.elderlycaresystem.mapper.OperationLogMapper;
import com.neusoft.elderlycaresystem.service.OperationLogService;
import org.springframework.stereotype.Service;

@Service
public class OperationLogServiceImpl extends ServiceImpl<OperationLogMapper, OperationLog> implements OperationLogService {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\service\impl\SysUserServiceImpl.java

``java

package com.neusoft.elderlycaresystem.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.neusoft.elderlycaresystem.entity.SysUser;
import com.neusoft.elderlycaresystem.mapper.SysUserMapper;
import com.neusoft.elderlycaresystem.service.SysUserService;
import org.springframework.stereotype.Service;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\service\BedService.java

``java

package com.neusoft.elderlycaresystem.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neusoft.elderlycaresystem.entity.Bed;

public interface BedService extends IService<Bed> {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\service\CustomerService.java

``java

package com.neusoft.elderlycaresystem.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neusoft.elderlycaresystem.entity.Customer;

public interface CustomerService extends IService<Customer> {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\service\NursingRecordService.java

``java

package com.neusoft.elderlycaresystem.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neusoft.elderlycaresystem.entity.NursingRecord;

public interface NursingRecordService extends IService<NursingRecord> {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\service\OperationLogService.java

``java

package com.neusoft.elderlycaresystem.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neusoft.elderlycaresystem.entity.OperationLog;

public interface OperationLogService extends IService<OperationLog> {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\service\SysUserService.java

``java

package com.neusoft.elderlycaresystem.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.neusoft.elderlycaresystem.entity.SysUser;

public interface SysUserService extends IService<SysUser> {
}
``

---

## src\main\java\com\neusoft\elderlycaresystem\ElderlyCareSystemApplication.java

``java

package com.neusoft.elderlycaresystem;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.EventListener;
import org.springframework.boot.context.event.ApplicationReadyEvent;

@SpringBootApplication
@MapperScan("com.neusoft.elderlycaresystem.mapper")
public class ElderlyCareSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(ElderlyCareSystemApplication.class, args);
    }

    // 鍚姩鑷姩鎵撳紑娴忚鍣?
    @EventListener(ApplicationReadyEvent.class)
    public void openBrowserAfterStart() {
        String visitUrl = "http://localhost:8080";
        try {
            Thread.sleep(1000);
            Runtime.getRuntime().exec("cmd /c start " + visitUrl);
            System.out.println("鉁?宸茶Е鍙戣嚜鍔ㄦ墦寮€娴忚鍣?);
        } catch (Exception e) {
            System.out.println("鉂?鑷姩鎵撳紑娴忚鍣ㄥけ璐ワ紝璇锋墜鍔ㄨ闂細" + visitUrl);
            e.printStackTrace();
        }
    }

    // MyBatis-Plus鍒嗛〉鎻掍欢
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }
}
``

---

## src\main\resources\application.properties
``server.port=8080
# MySQL
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/elderly_care?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=123456

# MyBatis Plus
mybatis-plus.mapper-locations=classpath:/mapper/*.xml
mybatis-plus.type-aliases-package=com.neusoft.elderlycaresystem.entity

# ??
mybatis-plus.configuration.log-impl=org.apache.ibatis.logging.stdout.StdOutImpl
spring.thymeleaf.cache=false``
---

## src\main\resources\templates\index.html
``<!DOCTYPE html>
<html lang="zh-CN" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>涓滆蒋棰愬吇涓績绠＄悊绯荤粺</title>
    <style>
        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
            font-family: "Microsoft Yahei";
        }
        body {
            display: flex;
        }
        /* 宸︿晶渚ц竟鏍?*/
        .sidebar {
            width: 180px;
            background: #0f4c5c;
            color: white;
            padding: 20px 0;
            height: 100vh;
        }
        .sidebar .title {
            padding: 0 20px 30px;
            font-size: 18px;
            font-weight: bold;
        }
        .sidebar .mode-tip {
            font-size: 12px;
            opacity: 0.8;
            margin: 6px 0 20px;
        }
        .sidebar .menu-item {
            padding: 14px 20px;
            cursor: pointer;
            font-size: 14px;
        }
        .sidebar .menu-item.active {
            background: #237082;
        }
        /* 涓诲唴瀹瑰尯 */
        .main {
            flex: 1;
            padding: 24px;
            background: #f8fcfd;
        }
        .page-header {
            display: flex;
            justify-content: space-between;
            margin-bottom: 24px;
        }
        .page-header h1 {
            font-size: 22px;
            color: #0f4c5c;
        }
        .header-right {
            display: flex;
            gap: 16px;
            align-items: center;
        }
        .user-select {
            padding: 6px 12px;
            border: 1px solid #cce5ea;
            border-radius: 4px;
            background: white;
        }
        .reset-btn {
            padding: 6px 12px;
            background: #cce5ea;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .desc-text {
            color: #555;
            margin: 10px 0 20px;
            font-size: 14px;
        }
        .tip-row {
            display: flex;
            gap: 10px;
            margin-bottom: 30px;
        }
        .tip-tag {
            padding: 4px 10px;
            background: #e6f4f7;
            border-radius: 12px;
            font-size: 13px;
        }
        .container-row {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }
        .card-wrap {
            display: grid;
            grid-template-columns: 1fr 1fr 1fr 1fr;
            gap: 16px;
            margin-bottom: 20px;
        }
        .stat-card {
            background: white;
            padding: 16px;
            border-radius: 6px;
        }
        .stat-card h2 {
            font-size: 28px;
            color: #0f4c5c;
            margin-bottom: 8px;
        }
        .stat-card p {
            font-size: 13px;
            color: #666;
        }
        .table-card {
            background: white;
            padding: 16px;
            border-radius: 6px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 10px;
        }
        td, th {
            border: 1px solid #eee;
            padding: 10px;
            font-size: 14px;
        }
        .log-card {
            background: white;
            padding: 16px;
            border-radius: 6px;
        }
        .log-item {
            padding: 8px 0;
            border-bottom: 1px solid #f0f0f0;
            font-size: 13px;
            color: #444;
        }
        .right-desc {
            background: white;
            padding: 16px;
            border-radius: 6px;
        }
    </style>
</head>
<body>
<!-- 宸︿晶鑿滃崟 -->
<div class="sidebar">
    <div class="title">
        <div>棰?/div>
        <div>涓滆蒋棰愬吇涓績绠＄悊绯荤粺</div>
        <div class="mode-tip">褰撳墠妯″紡锛氬仴搴风瀹?/div>
    </div>
    <div class="menu-item active">鎬昏<br><small>涓氬姟閾捐矾鍜屽綋鍓嶇姸鎬?/small></div>
    <div class="menu-item">鍏ヤ綇<br><small>鐧昏銆侀€夊簥銆佸畾绾?/small></div>
    <div class="menu-item">鎶ょ悊<br><small>鏂板鎶ょ悊璁板綍</small></div>
    <div class="menu-item">澶栧嚭/閫€浣?br><small>瀹℃壒鍜岄噴鏀惧簥浣?/small></div>
    <div class="menu-item">浠ｇ爜璇存槑<br><small>鍔熻兘濡備綍瀵瑰簲浠ｇ爜</small></div>
</div>

<!-- 涓诲唴瀹瑰尯鍩?-->
<div class="main">
    <div class="page-header">
        <div>
            <h1>涓滆蒋棰愬吇涓績涓氬姟婕旂ず</h1>
            <p class="desc-text">鎶?鈥滃叆浣?- 鎶ょ悊 - 澶栧嚭 - 閫€浣忊€?涓叉垚涓€鏉″彲鎿嶄綔鐨勪笟鍔＄嚎<br>杩欎釜椤甸潰鍙繚鐣欐渶闇€瑕佽娓呮鐨勬牳蹇冩祦绋嬶紝閲嶇偣灞曠ず鏁版嵁濡備綍璺熺潃涓氬姟鐘舵€佸彉鍖栥€?/p>
            <div class="tip-row">
                <span class="tip-tag">褰撳墠瀹㈡埛锛?span th:text="${currCust.name}"></span>锛?span th:text="${currCust.age}"></span>宀侊紝鎴?锛?span th:text="${currCust.level}"></span>銆?/span>
                <span class="tip-tag">鐘舵€侊細<span th:text="${currCust.status}"></span></span>
                <span class="tip-tag">搴婁綅锛?span th:text="${currCust.bedState}"></span></span>
                <span class="tip-tag">鑶抽锛?span th:text="${currCust.diet}"></span></span>
            </div>
        </div>
        <div class="header-right">
            <div class="user-select">鍋ュ悍绠″</div>
            <button class="reset-btn">閲嶇疆绀轰緥</button>
        </div>
    </div>

    <!-- 椤堕儴鍥涘紶缁熻鍗＄墖锛堝畬鍏ㄥ姩鎬侊級 -->
    <div class="card-wrap">
        <div class="stat-card">
            <h2 th:text="${liveCustomerCount}"></h2>
            <p>鍦ㄤ綇瀹㈡埛</p>
        </div>
        <div class="stat-card">
            <h2 th:text="${freeBedCount}"></h2>
            <p>绌洪棽搴婁綅</p>
        </div>
        <div class="stat-card">
            <h2 th:text="${nursingTotal}"></h2>
            <p>鎶ょ悊璁板綍</p>
        </div>
        <div class="stat-card">
            <h2>鍋ュ悍绠″</h2>
            <p>绯荤粺瑙掕壊</p>
        </div>
    </div>

    <div class="container-row">
        <!-- 宸︿晶锛氬綋鍓嶄笟鍔＄姸鎬佽〃鏍?-->
        <div class="table-card">
            <h3>褰撳墠涓氬姟鐘舵€?/h3>
            <p class="desc-text">婕旂ず鏃跺厛璁茶繖鍧楋紝鍐嶅垏鍒板叿浣撻〉闈€?/p>
            <table>
                <tr>
                    <td>瀹㈡埛</td>
                    <td th:text="${currCust.name}"></td>
                    <td>鍏ヤ綇瀵硅薄</td>
                </tr>
                <tr>
                    <td>鎴块棿 / 搴婁綅</td>
                    <td th:text="${currCust.room}+'-/'+${currCust.bed}"></td>
                    <td>搴婁綅璧勬簮</td>
                </tr>
                <tr>
                    <td>鎶ょ悊绾у埆</td>
                    <td th:text="${currCust.level}"></td>
                    <td>鏈嶅姟寮哄害</td>
                </tr>
                <tr>
                    <td>鐘舵€?/td>
                    <td th:text="${currCust.status}"></td>
                    <td>鏄惁鍦ㄤ綇銆佸鍑烘垨閫€浣?/td>
                </tr>
                <tr>
                    <td>瀹跺睘鑱旂郴</td>
                    <td th:text="${currCust.contact}"></td>
                    <td>绱ф€ヨ仈缁?/td>
                </tr>
            </table>
        </div>

        <!-- 鍙充晶锛氳繎鏈熸棩蹇楋紙寰幆鏁版嵁搴撶湡瀹炴棩蹇楋級 -->
        <div class="log-card">
            <h3>杩戞湡鏃ュ織</h3>
            <p class="desc-text">姣忔鎿嶄綔閮戒細鍦ㄨ繖閲岀暀涓€鏉＄畝鐭褰曘€?/p>
            <div th:each="log : ${logList}" class="log-item" th:text="${log.logText}"></div>
        </div>
    </div>

    <div style="margin-top:20px" class="right-desc">
        <h3>姣忔棩鑶抽绀轰緥</h3>
    </div>
</div>
</body>
</html>``
---

## src\main\resources\customer-test.http
``### 1. POST 鏂板瀹㈡埛
POST http://127.0.0.1:8080/customer/add
Content-Type: application/json

{
  "name": "鏉庡洓",
  "age": 76,
  "room": "205",
  "bed": "02",
  "level": "浜岀骇鎶ょ悊",
  "status": "鍏ヤ綇",
  "bedState": "宸插崰",
  "contact": "13900139000",
  "diet": "浣庣洂楗"
}

### 2. PUT 淇敼瀹㈡埛锛堜慨鏀筰d=1鏁版嵁锛?
PUT http://127.0.0.1:8080/customer/update
Content-Type: application/json

{
  "id": 1,
  "name": "寮犱笁",
  "age": 83,
  "room": "301",
  "bed": "01",
  "level": "涓€绾ф姢鐞?,
  "status": "鍏ヤ綇",
  "bedState": "宸插崰",
  "contact": "13800138000",
  "diet": "杞儌楗"
}

### 3. DELETE 鍒犻櫎id=2瀹㈡埛
DELETE http://127.0.0.1:8080/customer/2
### 1. 搴婁綅妯″潡锛氭煡璇㈡墍鏈夌┖闂插簥浣嶏紙鍏ヤ綇閫夊簥涓嬫媺瑕佺敤锛?
GET http://127.0.0.1:8080/bed/free

### 2. 搴婁綅妯″潡锛氬叏閮ㄥ簥浣?
GET http://127.0.0.1:8080/bed/list

### 3. 鎶ょ悊璁板綍锛氭牴鎹鎴稩D鏌ヨ褰曪紙绀轰緥瀹㈡埛id=2锛?
GET http://127.0.0.1:8080/nursing/list/2

### 4. 鏂板鎶ょ悊璁板綍
POST http://127.0.0.1:8080/nursing/add
Content-Type: application/json

{
  "customerId":2,
  "content":"姣忔棩娴嬭鍘嬶紝姝ｅ父",
  "operator":"鍋ュ悍绠″"
}

### 5. 鏌ョ湅鍏ㄩ儴鎿嶄綔鏃ュ織锛堥椤点€岃繎鏈熸棩蹇椼€嶆暟鎹潵婧愶級
GET http://127.0.0.1:8080/log/list

### 6. 鐧诲綍娴嬭瘯锛堣处鍙穉dmin/123456锛?
POST http://127.0.0.1:8080/user/login
Content-Type: application/json

{
  "username":"admin",
  "password":"123456"
}``
---

## pom.xml
``<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="https://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">

    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.0</version>
        <relativePath/>
    </parent>

    <groupId>com.neusoft</groupId>
    <artifactId>elderly-care-system</artifactId>
    <version>1.0</version>

    <properties>
        <java.version>17</java.version>
        <mybatis-plus.version>3.5.7</mybatis-plus.version>
    </properties>

    <dependencies>

        <!-- Web -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>

        <!-- Thymeleaf -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-thymeleaf</artifactId>
        </dependency>

        <!-- Boot3 涓撶敤 MyBatis-Plus -->
        <dependency>
            <groupId>com.baomidou</groupId>
            <artifactId>mybatis-plus-spring-boot3-starter</artifactId>
            <version>${mybatis-plus.version}</version>
        </dependency>

        <!-- MySQL -->
        <dependency>
            <groupId>com.mysql</groupId>
            <artifactId>mysql-connector-j</artifactId>
            <scope>runtime</scope>
        </dependency>

        <!-- Lombok -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <optional>true</optional>
        </dependency>

        <!-- 娴嬭瘯 -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>

    </dependencies>

    <build>
        <plugins>

            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>

        </plugins>
    </build>

</project>``

