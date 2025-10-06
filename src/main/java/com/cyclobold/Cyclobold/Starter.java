package com.cyclobold.Cyclobold;

import org.springframework.stereotype.Component;


@Component
public class Starter {
public String SayHello(){
return """
        welcome to Application
        ----------------------
        Simple welcome application
        """;
}


public void loadHomepage()
{
        System.out.println("Welcome Home");
}}
