package com.vibe.fullstack.service.demo.controller;

import com.vibe.fullstack.common.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    @GetMapping("/hello")
    public R<String> hello() {
        return R.ok("Hello from vibe-service-demo!");
    }
}
