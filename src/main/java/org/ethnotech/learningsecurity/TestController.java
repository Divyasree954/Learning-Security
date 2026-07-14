package org.ethnotech.learningsecurity;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.net.ssl.HandshakeCompletedEvent;

@RestController
public class TestController {

    @GetMapping("/hello")
    public String display(HttpServletRequest request){

        return "hello world" +request.getSession().getId();
    }

}
