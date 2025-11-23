package com.ankit.springdemoproject

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("api/helloworld")
class HelloWorldContainer {

    @GetMapping
    fun greet() = "Hello World! into Spring Demo Project!"
}