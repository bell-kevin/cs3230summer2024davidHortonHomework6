package com.weber.cs3230;

import com.google.gson.Gson;
import com.weber.cs3230.dto.Metric;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;

@Component
public class MetricsRecorder {

    private static final String APP_NAME = "cs3230-student-4-5c0302076aeb";
    private static final String URL_STRING = "https://alexa-ghost.herokuapp.com/metric";

    private final HttpCommunicator<Metric> httpCommunicator;

    public MetricsRecorder() {
        this.httpCommunicator = new HttpCommunicator<>();
    }

    public void recordEvent(String eventName) {
        Metric metric = new Metric();
        metric.setAppName(APP_NAME);
        metric.setEventName(eventName);

        final String json = new Gson().toJson(metric);

        Metric responseMetric = httpCommunicator.communicate(HttpMethod.POST, URL_STRING, json, Metric.class);

        // Debug to see if the metricID is populated
        System.out.println("Response Metric ID: " + responseMetric.getMetricID());
    }
}
