package com.weber.cs3230;

import java.util.List;

public class WhoIsYourCreatorAnswerGenerator extends AnswerGenerator{
    private static final List<String> ANSWERS = List.of(
            "I was created by a Java programmer.",
            "A Java programmer brought me to life."
    );

    @Override
    public List<String> getAnswers() {
        return ANSWERS;
    }
}
