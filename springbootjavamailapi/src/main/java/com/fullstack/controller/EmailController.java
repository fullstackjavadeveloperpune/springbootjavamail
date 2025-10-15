package com.fullstack.controller;

import com.fullstack.model.EmailModel;
import com.fullstack.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
@Slf4j
@RequiredArgsConstructor
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody EmailModel emailModel) {

        log.info("Sending Email: " + emailModel.getToEmail() + "\t" + emailModel.getCcEmail());

        emailService.sendEmail(emailModel);

        return new ResponseEntity<>("Email Sent Successfully!!!!!!", HttpStatus.OK);
    }


}
