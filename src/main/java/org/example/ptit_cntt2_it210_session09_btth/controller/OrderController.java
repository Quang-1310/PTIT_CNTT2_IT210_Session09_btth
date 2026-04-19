package org.example.ptit_cntt2_it210_session09_btth.controller;

import org.example.ptit_cntt2_it210_session09_btth.model.OrderDto;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@SessionAttributes("orderData")
public class OrderController {

    @GetMapping("/")
    public String index() {
        return "index";
    }
}