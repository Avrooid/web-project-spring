package com.flashframe.controller;

import com.flashframe.dto.common.ApiMessageResponse;
import com.flashframe.dto.contact.ContactRequest;
import com.flashframe.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/contacts")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiMessageResponse send(@Valid @RequestBody ContactRequest request) {
        contactService.sendMessage(request);
        return new ApiMessageResponse("Сообщение отправлено");
    }
}
