package com.liseng.helper.service;

import org.springframework.stereotype.Service;

@Service
public class EchoService {

    public String echo(String text) {
        return text;
    }
}
