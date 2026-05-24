package com.example.demo;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@RestController
public class HomeController {

    @GetMapping(value = {"/", "/index.html"}, produces = MediaType.TEXT_HTML_VALUE)
    public String home() throws IOException {
        ClassPathResource resource = new ClassPathResource("static/index.html");
        if (resource.exists()) {
            return StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
        }
        return fallbackHtml();
    }

    private String fallbackHtml() {
        return "<!DOCTYPE html><html lang=\"zh-CN\"><head><meta charset=\"UTF-8\">"
                + "<title>Spring Boot Demo</title></head><body>"
                + "<h1>Spring Boot 简单示例</h1>"
                + "<p>首页已加载。接口地址：<a href=\"/api/hello\">/api/hello</a></p>"
                + "</body></html>";
    }
}
