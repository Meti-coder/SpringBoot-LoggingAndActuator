package com.modus.logging.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class MyController {
//    private static final Logger log=LoggerFactory.getLogger(MyController.class);

    @GetMapping("/print")
    public String print(){
        log.trace("info message");
        log.debug("error message");
        log.info("warning message");
        log.warn("debug message");
        log.error("trace message");

        return "Welcome";
    }
}
