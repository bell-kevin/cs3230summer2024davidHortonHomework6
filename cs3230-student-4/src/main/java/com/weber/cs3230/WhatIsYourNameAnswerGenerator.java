package com.weber.cs3230;

import java.util.List;

public class WhatIsYourNameAnswerGenerator extends AnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "I am a chatbot, I don't have a personal name.",
            "You can call me ChatBot."
    );

    @Override
    public List<String> getAnswers() {
        return ANSWERS;
    }
}
