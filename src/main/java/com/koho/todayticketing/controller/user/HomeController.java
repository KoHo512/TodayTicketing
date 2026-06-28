package com.koho.todayticketing.controller.user;

import com.koho.todayticketing.mapper.TestMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final TestMapper testMapper;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("time", testMapper.getTime());

        return "user/index";
    }
}
