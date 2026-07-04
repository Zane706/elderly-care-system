package com.neusoft.elderlycaresystem.controller;

import com.neusoft.elderlycaresystem.entity.Bed;
import com.neusoft.elderlycaresystem.entity.Customer;
import com.neusoft.elderlycaresystem.entity.OperationLog;
import com.neusoft.elderlycaresystem.service.BedService;
import com.neusoft.elderlycaresystem.service.CustomerService;
import com.neusoft.elderlycaresystem.service.NursingRecordService;
import com.neusoft.elderlycaresystem.service.OperationLogService;
import javax.servlet.http.HttpSession;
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

    /**
     * 妫€鏌ョ櫥褰曠姸鎬侊紝鏈櫥褰曡烦杞櫥褰曢〉
     */
    private boolean checkLogin(HttpSession session) {
        return session.getAttribute("loginUser") != null;
    }

    // ========== 椤甸潰璺敱 ==========

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/")
    public String index(HttpSession session, Model model) {
        if (!checkLogin(session)) {
            return "redirect:/login";
        }
        // 缁熻鏁版嵁
        long freeBedCount = bedService.lambdaQuery().eq(Bed::getStatus, "绌洪棽").count();
        long liveCustomerCount = customerService.lambdaQuery().eq(Customer::getStatus, "鍏ヤ綇").count();
        long nursingTotal = nursingRecordService.count();
        long totalCustomer = customerService.count();
        model.addAttribute("freeBedCount", freeBedCount);
        model.addAttribute("liveCustomerCount", liveCustomerCount);
        model.addAttribute("nursingTotal", nursingTotal);
        model.addAttribute("totalCustomer", totalCustomer);

        // 杩戞湡鏃ュ織
        List<OperationLog> logList = logService.lambdaQuery()
                .orderByDesc(OperationLog::getCreateTime)
                .last("limit 10")
                .list();
        model.addAttribute("logList", logList);

        // 褰撳墠涓氬姟鐘舵€侊紙绗竴鏉″湪浣忓鎴凤級
        Customer liveCustomer = customerService.lambdaQuery()
                .eq(Customer::getStatus, "鍏ヤ綇")
                .last("limit 1")
                .one();
        model.addAttribute("currCust", liveCustomer);
        model.addAttribute("currentPage", "dashboard");
        model.addAttribute("loginUser", session.getAttribute("loginUser"));
        return "index";
    }

    @GetMapping("/customer")
    public String customerPage(HttpSession session, Model model) {
        if (!checkLogin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("currentPage", "customer");
        model.addAttribute("loginUser", session.getAttribute("loginUser"));
        return "customer";
    }

    @GetMapping("/bed")
    public String bedPage(HttpSession session, Model model) {
        if (!checkLogin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("currentPage", "bed");
        model.addAttribute("loginUser", session.getAttribute("loginUser"));
        return "bed";
    }

    @GetMapping("/nursing")
    public String nursingPage(HttpSession session, Model model) {
        if (!checkLogin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("currentPage", "nursing");
        model.addAttribute("loginUser", session.getAttribute("loginUser"));
        return "nursing";
    }

    @GetMapping("/user")
    public String userPage(HttpSession session, Model model) {
        if (!checkLogin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("currentPage", "user");
        model.addAttribute("loginUser", session.getAttribute("loginUser"));
        return "user";
    }

    @GetMapping("/log")
    public String logPage(HttpSession session, Model model) {
        if (!checkLogin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("currentPage", "log");
        model.addAttribute("loginUser", session.getAttribute("loginUser"));
        return "log";
    }
}

