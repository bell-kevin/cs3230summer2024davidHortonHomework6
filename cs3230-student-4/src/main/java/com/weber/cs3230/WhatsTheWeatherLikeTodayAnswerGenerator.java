package com.weber.cs3230;

import java.util.List;

public class WhatsTheWeatherLikeTodayAnswerGenerator extends AnswerGenerator {
    private static final List<String> ANSWERS = List.of(
            "I'm not connected to the internet, so I can't check.",
            "As a bot, I don't have real-time capabilities."
    );

    @Override
    public List<String> getAnswers() {
        return ANSWERS;
    }
}
