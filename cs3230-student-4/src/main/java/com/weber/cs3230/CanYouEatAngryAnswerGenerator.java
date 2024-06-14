package com.weber.cs3230;

import java.util.List;

public class CanYouEatAngryAnswerGenerator extends AngryAnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "As a program, I don't require food or drink",
            "I don't eat or drink. I run on code!"
    );

    @Override
    public List<String> getAnswers() {
        return ANSWERS;
    }
}