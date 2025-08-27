package com.project.spring_boot_template.index.controller;

import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;


@Slf4j
@RestController
public class IndexRestController {
    @GetMapping("/")
    public String index() {
        return "Hello World!!";
    }
}
