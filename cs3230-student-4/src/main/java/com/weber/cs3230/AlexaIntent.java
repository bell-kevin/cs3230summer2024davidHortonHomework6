package com.weber.cs3230;

import java.util.Arrays;

public enum AlexaIntent {
    HOW_ARE_YOU("HowAreYou", new HowAreYouAnswerGenerator()),
    WHAT_IS_YOUR_FAVORITE_COLOR("WhatIsYourFavoriteColor", new WhatIsYourFavoriteColorAnswerGenerator()),
    TELL_ME_A_JOKE("TellMeAJoke", new TellMeJokeAnswerGenerator()),
    WHATS_THE_WEATHER_LIKE_TODAY("WhatsTheWeatherLikeToday", new WhatsTheWeatherLikeTodayAnswerGenerator()),
    WHO_IS_YOUR_CREATOR("WhoIsYourCreator", new WhoIsYourCreatorAnswerGenerator()),
    WHAT_IS_YOUR_NAME("WhatIsYourName", new WhatIsYourNameAnswerGenerator()),
    CAN_YOU_TELL_ME_A_FACT("CanYouTellMeFact", new CanYouTellMeFactAngryAnswerGenerator()),
    WHAT_IS_THE_MEANING_OF_LIFE("WhatIsTheMeaningOfLife", new WhatIsTheMeaningOfLifeAnswerGenerator()),
    DO_YOU_SLEEP("DoYouSleep", new DoYouSleepAnswerGenerator()),
    CAN_YOU_EAT("CanYouEat", new CanYouEatAngryAnswerGenerator());

    private final String intentName;
    private final AnswerGenerator answerGenerator;

    AlexaIntent(String intentName, AnswerGenerator answerGenerator) {
        this.intentName = intentName;
        this.answerGenerator = answerGenerator;
    }

    public String getIntentName() {
        return intentName;
    }

    public AnswerGenerator getAnswerGenerator() {
        return answerGenerator;
    }

    public static AlexaIntent fromString(String intentName) {
        AlexaIntent foundIntent = Arrays.stream(AlexaIntent.values())
                .filter(intent -> intent.getIntentName().equalsIgnoreCase(intentName))
                .findFirst()
                .orElse(null);

        if (foundIntent != null) {
            // Call MetricsRecorder to record the event
            new MetricsRecorder().recordEvent(foundIntent.getIntentName());
        }

        return foundIntent;
    }
}
