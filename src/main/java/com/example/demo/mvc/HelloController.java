package com.example.demo.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller("mvcHelloController")  // expliziter Bean-Name
public class HelloController {

    static public void helloWorld() {

        int x = 33;


    }

    @GetMapping("/mvc/hello")
    @ResponseBody
    public String hello() {
        return "Hello from MVC Controller";
    }

    @Override
    public String toString() {
        return "HelloController{}";
    }

    static class Hello {
        private String name;
        private Integer age;

        public Hello() {
        }

        public Hello(String name, Integer age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getAge() {
            return age;
        }

        public void setAge(Integer age) {
            this.age = age;
        }
    }
}
