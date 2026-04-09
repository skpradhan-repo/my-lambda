package com.example.lambda;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

public class Handler implements RequestHandler<String, String> {

    @Override
    public String handleRequest(String input, Context context) {
        String result = "Hello, " + input + "! This is JDK 17 Lambda.";
        System.out.println(result);  // logs locally or in Lambda CloudWatch
        return result;
    }
}