package com.celada.spring_rabbitmq;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class TestDTO {
    private String text;
    private int number;
    private float decimal;
    private boolean hasSomething;
    private List<String> list;
    private Map<String, String> map;
}
