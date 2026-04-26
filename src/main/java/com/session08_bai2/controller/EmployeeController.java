package com.session08_bai2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

// Lưu ý: Nếu bạn sử dụng phiên bản Java EE / Jakarta EE mới (Spring 6), 
// hãy đổi javax.validation.Valid thành jakarta.validation.Valid
import javax.validation.Valid;

import com.session08_bai2.dto.EmployeeDto;

@Controller
public class EmployeeController {

    @PostMapping("/hr/add-employee")
    public String saveEmployee(
            // Sửa lỗi: Đưa BindingResult lên ngay sát sau đối tượng được validate
            @Valid @ModelAttribute("employee") EmployeeDto employee,
            BindingResult bindingResult, 
            Model model) {

        if (bindingResult.hasErrors()) {
            return "employee-form"; // Trả lại trang form nếu có lỗi
        }

        // Gọi Service lưu vào DB...
        return "redirect:/hr/success";
    }
}
