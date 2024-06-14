package com.weber.cs3230;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AlexaIntentHandler {
    private MetricsRecorder metricsRecorder;

    @Autowired
    public AlexaIntentHandler(MetricsRecorder metricsRecorder) {
        this.metricsRecorder = metricsRecorder;
    }

    public String handleIntent(String intentName) {
        AlexaIntent intent = AlexaIntent.fromString(intentName);
        if (intent == null) {
            return null;
        }

        // Record the metric
        metricsRecorder.recordEvent(intentName);

        return intent.getAnswerGenerator().generateAnswer();
    }
}
