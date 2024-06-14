package com.weber.cs3230;

import java.util.List;

public class WhatIsTheMeaningOfLifeAnswerGenerator extends AnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "As a program, I don't have personal experiences, but many humans find meaning in connection with others, exploring interests, and pursuing goals.",
            "As a bot, I don't ponder existential questions. But some humans argue it's 42."
    );

    @Override
    public List<String> getAnswers() {
        return ANSWERS;
    }
}
