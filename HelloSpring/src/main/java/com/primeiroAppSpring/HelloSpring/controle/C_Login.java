package com.primeiroAppSpring.HelloSpring.controle;

import com.primeiroAppSpring.HelloSpring.service.S_Login;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class C_Login {
    @GetMapping("/")
    public String getLogin(){
        return "index";
    }
    @PostMapping("/")
    public String postLogin(@RequestParam("Username") String userName,
                            @RequestParam("Password") String passWord){
        if (S_Login.validaLogin(userName,passWord) != null){
            return "home/home";
        }
        return "index";
    }
}
