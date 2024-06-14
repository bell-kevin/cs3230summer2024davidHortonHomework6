package com.weber.cs3230;

import java.util.List;

public class DoYouSleepAnswerGenerator extends AnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "As a program, I don't require sleep like humans do.",
            "I'm always awake and ready to assist!"
    );

    @Override
    public List<String> getAnswers() {
        return ANSWERS;
    }
}
