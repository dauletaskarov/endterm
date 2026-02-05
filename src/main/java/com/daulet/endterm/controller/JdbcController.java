package com.daulet.endterm.controller;

import com.daulet.endterm.jdbc.JdbcProbe;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JdbcController {

    private final JdbcProbe jdbcProbe;

    public JdbcController(JdbcProbe jdbcProbe) {
        this.jdbcProbe = jdbcProbe;
    }

    @GetMapping("/jdbc/test")
    public String testJdbc() throws Exception {
        return jdbcProbe.testConnection();
    }
}
