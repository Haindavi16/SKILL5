package com.klu;

import org.springframework.stereotype.Component;

@Component
public class Certificate {

    private int id;
    private String name;
    private String dateOfCompletion;

    public Certificate() {
        this.id = 201;
        this.name = "Spring Framework";
        this.dateOfCompletion = "15-02-2025";
    }

    @Override
    public String toString() {
        return "Certificate Details [ID=" + id +
                ", Name=" + name +
                ", Date=" + dateOfCompletion + "]";
    }
}