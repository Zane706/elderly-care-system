package com.neusoft.carecenter.controller;

import com.neusoft.carecenter.entity.Bed;
import com.neusoft.carecenter.entity.Customer;
import com.neusoft.carecenter.entity.OperationLog;
import com.neusoft.carecenter.service.BedService;
import com.neusoft.carecenter.service.CustomerService;
import com.neusoft.carecenter.service.NursingRecordService;
import com.neusoft.carecenter.service.OperationLogService;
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
        // 统计数据
        long freeBedCount = bedService.lambdaQuery().eq(Bed::getStatus, "空闲").count();
        long liveCustomerCount = customerService.lambdaQuery().eq(Customer::getStatus, "入住").count();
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
                .eq(Customer::getStatus, "入住")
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

        @GetMapping("/diet")
    public String dietPage(HttpSession session, Model model) {
        if (!checkLogin(session)) {
            return "redirect:/login";
        }
        model.addAttribute("currentPage", "diet");
        model.addAttribute("loginUser", session.getAttribute("loginUser"));
        return "diet";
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

