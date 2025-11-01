package com.kilka.springweb.controller;

import com.kilka.springweb.model.entity.Game;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/web")
public class WebController {

    @PostMapping("/nameage")
    public ResponseEntity<String> nameAge(@RequestParam String name, @RequestParam int age){
        System.out.println(name);
        System.out.println(age);
        return ResponseEntity.status(200).build();
    }

    @PostMapping("/login/{login}")
    public ResponseEntity<String> login(@PathVariable String login){
        System.out.println(login);
        return ResponseEntity.status(201).body("ok");
    }

    @PostMapping("/game")
    public ResponseEntity<Game> game(@RequestBody Game game){
        System.out.println(game.getName());
        return ResponseEntity.status(200).body(game);
    }

//    @PostMapping("/head")
//    public ResponseEntity<String> language(@RequestHeader(name = "id") String id, @RequestHeader String language){
//        System.out.println(id);
//        System.out.println(language);
//        return ResponseEntity.status(401).build();
//    }

    @PostMapping("/head")
    public ResponseEntity<String> language(HttpServletRequest httpServletRequest){
        System.out.println(httpServletRequest.getHeader("id"));
        System.out.println(httpServletRequest.getHeader("language"));

        return ResponseEntity.status(401).build();
    }

}
