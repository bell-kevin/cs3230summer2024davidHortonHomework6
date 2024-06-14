package com.weber.cs3230;

import java.util.List;

public class CanYouTellMeFactAngryAnswerGenerator extends AngryAnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "Did you know? The Eiffel Tower can be 15 cm taller during the summer due to the expansion of the iron on hot days",
            "Here's a fun fact: A day on Venus is longer than a year on Venus"
    );

    @Override
    public List<String> getAnswers() {
        return ANSWERS;
    }
}