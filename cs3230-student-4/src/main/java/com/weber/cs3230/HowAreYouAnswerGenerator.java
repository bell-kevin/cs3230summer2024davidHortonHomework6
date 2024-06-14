package com.weber.cs3230;

import java.util.List;

public class HowAreYouAnswerGenerator extends AnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "I'm just a program, so I don't have feelings.",
            "As a bot, I don't have feelings, but I'm functioning as expected!"
    );

    @Override
    public List<String> getAnswers() {
        return ANSWERS;
    }
}
