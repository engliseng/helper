package com.liseng.helper.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ResultMessage {

    private String status;
    private int code;
    private String message;
}
