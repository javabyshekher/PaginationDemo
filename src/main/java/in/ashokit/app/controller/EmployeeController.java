package in.ashokit.app.controller;

import in.ashokit.app.entity.Employee;
import in.ashokit.app.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmployeeController {
    @Autowired
    EmployeeService service;

    @GetMapping(value = "/")
    public String returnIndexPage() {
        return "index";
    }

    @GetMapping(value = "/employees")
    public String getEmployees(@RequestParam(defaultValue = "0") int pageNumber,@RequestParam(defaultValue = "5") int pageSize, Model model) {
        Page<Employee> page = service.fetchEmployeesOfPage(pageNumber, pageSize);
        model.addAttribute("employees", page.getContent());
        model.addAttribute("pageNumber", page.getNumber());
        model.addAttribute("hasNext", page.hasNext());
        model.addAttribute("hasPrevious", page.hasPrevious());
        model.addAttribute("pageSize", pageSize);
        return "view";
    }
}
