package com.weber.cs3230;

import java.util.List;
import java.util.Random;

public abstract class AnswerGenerator {
    protected static final Random RANDOM = new Random();

    public abstract List<String> getAnswers();

    public String generateAnswer() {
        List<String> answers = getAnswers();
        return answers.get(RANDOM.nextInt(answers.size()));
    }
}
