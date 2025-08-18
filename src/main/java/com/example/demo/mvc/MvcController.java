package com.example.demo.mvc;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Objects;

@Controller
public class MvcController {

    @GetMapping("/")
    public String getIndex(Model model, Authentication auth) {
        model.addAttribute("name",
                auth instanceof OAuth2AuthenticationToken oauth && oauth.getPrincipal() instanceof OidcUser oidc
                        ? oidc.getPreferredUsername()
                        : "");
        model.addAttribute("isAuthenticated",
                auth != null && auth.isAuthenticated());
        model.addAttribute("isNice",
                auth != null && auth.getAuthorities().stream().anyMatch(authority -> {
                    return Objects.equals("NICE", authority.getAuthority());
                }));
        return "index_page";
    }

    @GetMapping("/nice")
    public String getNice(Model model, Authentication auth) {
        return "nice_page";
    }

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
