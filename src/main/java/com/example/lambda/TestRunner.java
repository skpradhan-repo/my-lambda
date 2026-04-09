package com.example.lambda;

public class TestRunner {
    public static void main(String[] args) {
        Handler handler = new Handler();
        String result = handler.handleRequest("Local Test", null);
        System.out.println(result);
    }
}