//package com.javatechie.controller;
//
//import com.javatechie.tool.OpenAIChatToolCallingService;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/apiToolCalling")
//public class ToolCallingController {
//
//    private final OpenAIChatToolCallingService openAIChatToolCallingService;
//
//    public ToolCallingController(OpenAIChatToolCallingService openAIChatToolCallingService) {
//        this.openAIChatToolCallingService = openAIChatToolCallingService;
//    }
//
//
//    @GetMapping("/chat")
//    public String chat(@RequestParam String message) {
//        return openAIChatToolCallingService.askToAI(message);
//    }
//}
