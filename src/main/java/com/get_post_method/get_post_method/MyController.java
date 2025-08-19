package com.get_post_method.get_post_method;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class MyController {
    
    @GetMapping("get-method")
    public static String getMethodName(@RequestParam String f1,@RequestParam String f2) {
        String fn=f1+f2;
        return "get method"+fn;
    }

    @PostMapping("post-method")
    public static String postMethodName(@RequestBody String f1,@RequestParam String f2) {
        String fn=f1+f2;
        return "post method"+fn;
    }
    
    
}
