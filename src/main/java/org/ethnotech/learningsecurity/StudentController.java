package org.ethnotech.learningsecurity;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<StudentData>st=new ArrayList<>(List.of(
            new StudentData(1,"Ds",99),
            new StudentData(2,"Sree",56)
    ));
    @GetMapping("/getAll")
    public List<StudentData>getst()
    {
          return st;
    }

    @GetMapping("/getToken")
    public CsrfToken getToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/addstu")
    public String addstu(@RequestBody StudentData stt){
        st.add(stt);
        return "success";
    }


}
