package com.weber.cs3230;

public abstract class AngryAnswerGenerator extends AnswerGenerator {

    @Override
    public String generateAnswer() {
        String normalAnswer = super.generateAnswer();
        return normalAnswer.toUpperCase() + "!!!";
    }
}