package com.example.lambda;

import com.amazonaws.services.lambda.runtime.api.client.AWSLambda;

public class LambdaRunner {
    public static void main(String[] args) throws Throwable {
        AWSLambda.main(args);
    }
}