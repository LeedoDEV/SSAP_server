package com.sms.ssap;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class FirstLombok {
    private final String hello;
    private final int lombok;

    public static void main(String[] args) {
        FirstLombok firstLombok = new FirstLombok("Hello", 5);
        System.out.println(firstLombok.getHello());
        System.out.println(firstLombok.getLombok());
    }
}
