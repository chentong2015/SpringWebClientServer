package controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class RedirectController {

    @GetMapping("/v1/base1")
    @ResponseBody
    public String target1() {
        return "This is redirect 1 web page";
    }

    @GetMapping("/v2/base2")
    @ResponseBody
    public String target2() {
        return "This is redirect 2 web page";
    }
}
