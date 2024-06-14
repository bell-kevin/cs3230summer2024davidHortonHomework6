package com.weber.cs3230;

import java.util.List;

public class TellMeJokeAnswerGenerator extends AnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "Why don't scientists trust atoms? Because they make up everything!",
            "Have you heard about the mathematician who’s afraid of negative numbers? He will stop at nothing to avoid them!"
    );

    @Override
    public List<String> getAnswers() {
        return ANSWERS;
    }
}
