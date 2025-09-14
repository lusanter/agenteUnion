package com.lousanter.monitoreo.controller;

import com.lousanter.monitoreo.IA.IAService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class indexController {

    IAService iaService;

    @Autowired
    public indexController(IAService iaService){
       this.iaService = iaService;
    }

    @GetMapping({"/", "/home"})
    public String goToIndex(Model model) {
        return "home";
    }

    @GetMapping("/conversar")
    @ResponseBody
    public String conversar(@RequestParam String sms, HttpSession session) {

        String sessionId = session.getId();
        String response = iaService.procesarConVectorStore(sms, sessionId);
        System.out.println(response);
        return response;
    }




}
