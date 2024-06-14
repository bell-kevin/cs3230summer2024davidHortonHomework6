package com.weber.cs3230;

import java.util.List;

public class WhatIsYourFavoriteColorAnswerGenerator extends AnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "I don't have eyes to see colors.",
            "As a bot, I don't perceive colors."
    );

    @Override
    public List<String> getAnswers() {
        return ANSWERS;
    }
}
