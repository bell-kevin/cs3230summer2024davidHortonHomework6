<a name="readme-top"></a>

# CS 3230 Assignment #6

https://cs3230-student-4-5c0302076aeb.herokuapp.com/health

https://developer.amazon.com/alexa/console/ask/test/amzn1.ask.skill.aa1eedab-79be-45f4-b9ca-5fd0e78ceacf/development/en_US/

Goal: make a RESTful call to submit metrics using generics and start making your Alexa skill

Instructions:

● Do “git checkout -b assignment6” from the branch that has your work for assignment #5.

● Write some code:

○ Add this to your build.gradle’s dependencies section (and refresh gradle):

implementation group: 'com.google.code.gson', name: 'gson', version: '2.9.0'

○ Add this generic HttpCommunicator class to your project:

package com.weber.cs3230;

import org.springframework.http.HttpMethod;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class HttpCommunicator {

    public String communicate(HttpMethod method, String urlString) {
        return communicate(method, urlString, null);
    }

    public String communicate(HttpMethod method, String urlString, String payload) {
        try {
            final boolean hasPayload = payload != null && payload.trim().length() > 0;
            final URL url = new URL(urlString);
            final HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();
            urlConnection.setRequestMethod(method.name());
            urlConnection.setDoInput(true);
            urlConnection.setDoOutput(true);
            urlConnection.setReadTimeout(20_000); //20 second timeouts
            urlConnection.setConnectTimeout(20_000);
            urlConnection.setRequestProperty("Content-Type", "application/json");

            if (hasPayload) {
                try (OutputStreamWriter writer = new OutputStreamWriter(urlConnection.getOutputStream(), StandardCharsets.UTF_8)) {
                    writer.write(payload);
                }
            }

            final int statusCode = urlConnection.getResponseCode();
            final boolean goodResponseCode = statusCode < HttpURLConnection.HTTP_BAD_REQUEST;
            final InputStream inputStream;
            if(goodResponseCode) {
                inputStream = urlConnection.getInputStream();
            }
            else {
                inputStream = urlConnection.getErrorStream();
            }

            final String response = inputStreamToString(inputStream);
            //TODO parse this into a generic type
            return response;
        } catch (Exception e) {
            throw new RuntimeException("Failed to run communication for " + urlString + " " + method, e);
        }
    }

    private String inputStreamToString(final InputStream inputStream) throws IOException {
        final StringBuilder sb = new StringBuilder();
        try (inputStream;
             InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
             BufferedReader rd = new BufferedReader(reader)) {
            String line;
            while ((line = rd.readLine()) != null) {
                sb.append(line);
            }
        }
        return sb.toString();
    }
}


○ In the HttpCommunicator’s current state it takes in the URL, the HTTP method, and an
optional payload. For this assignment this is what will need to be passed to it:

■ URL string: https://alexa-ghost.herokuapp.com/metric

■ HttpMethod.POST

■ JSON payload:

{"appName": "daves_alexa_app", "eventName": "intent_received|oneofyourintentnames"}

○ The HttpCommunicator needs to change to be generic:

■ Change both methods in the HttpCommunicator to return a generic type and take
in a Class parameter of that same generic type

■ address the TODO and parse the response JSON to the generic type

● The last part of that method should look like this:

final String response = inputStreamToString(inputStream);

return new Gson().fromJson(response, clazz);

○ Add this Metric class to your project:

package com.weber.cs3230.dto;

import java.sql.Timestamp;

public class Metric {
    private long metricID;
    private String appName;
    private String eventName;
    private Timestamp dtStamp;

    public long getMetricID() {
        return metricID;
    }

    public void setMetricID(long metricID) {
        this.metricID = metricID;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public Timestamp getDtStamp() {
        return dtStamp;
    }

    public void setDtStamp(Timestamp dtStamp) {
        this.dtStamp = dtStamp;
    }
}

○ Create a class called MetricsRecorder (or something like that) which calls through to the
HttpCommunicator

■ Create a method which takes in one string for the eventName

■ Create a Metric object and populate the eventName and the appName

● the appName should be something unique to your application and can be
hard-coded

● you shouldn’t populate dtStamp or metricID

■ Use the following code to convert your Metric object to the JSON required by the
HttpCommunicator:

final String json = new Gson().toJson(metric);

■ The HttpCommunicator should return a Metric with the metricID populated. You
can debug to see if this is the case to make sure it is working.

○ Call the MetricsRecorder in a few different places in your code to submit metrics with
different eventName values

■ hint: it might be really nice to know which questions are getting asked more often
than others

○ To test your changes follow the instructions in this PDF:

How to simulate Alexa calls to your locally running service

Testing Alexa skill APIs in a local dev environment can be a pain because one of the
requirements that Amazon has for the API is that it can only accept skill-related calls from
Amazon. To make calls from your local machine (which is of course not Amazon) you need to
disable this check.

*Important: don’t do any of this in your Heroku app. You want the Heroku app to only allow calls
from Amazon to guarantee it is secure. These steps are only for your local dev environment.

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2020-07-40.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework5/blob/main/screenshots/Screenshot%20from%202024-06-06%2019-47-28.png)

● In IntelliJ edit the run configuration of your AlexaServiceApplication and in the “VM
Options” field paste this in:

-Dcom.amazon.speech.speechlet.servlet.disableRequestSignatureCheck=true

● If your service is already running from IntelliJ, restart it.

● In something like Postman or curl you just need to make a POST to
http://localhost:8080/alexa with this JSON request body:

{

"version":"1.0",

"session":{

"new":false,

"sessionId":"test",

"application":{

"applicationId":"test"

},

"attributes":{

"conversation":"true"

}

},

"request":{

"type":"IntentRequest",

"requestId":"123212321",

"locale":"en-US",

"timestamp":"2022-06-10T05:18:13Z",

"intent":{

"name":"intentNameFromYourEnum",

"confirmationStatus":"NONE"

}

}

}

The only part of that request body that needs to change is the “intentNameFromYourEnum”.

Change that to test the different possible intents.

That’s it! It should work now and you can debug it also.

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2022-09-22.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2021-55-57.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2021-56-21.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2021-56-57.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2021-57-17.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2022-12-04.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2022-12-38.png)

● Setup your Alexa skill! Nothing around this is due this week, but I recommend getting started.

○ Go to https://developer.amazon.com/alexa/console/ask and if you don’t have an Amazon
account go create one

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2022-29-20.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2022-30-58.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2022-34-32.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2022-36-17.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2022-36-27.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2022-36-44.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-10%2022-37-05.png)

○ Click “Create Skill” -> give it a name -> Under #1 select the “Custom” model -> Under #2
select “Provision your own” -> Click “Create skill” in the top right

○ Click “Start from Scratch” and then “Choose”

○ Click “Invocation Name” -> Come up with a good name -> “Save Model”

○ Create each of your intents. The name should match the intentName from the enum in
your code.

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2021-08-21.png)

■ Have a few utterances, so there’s not just one way of invoking each intent

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2021-08-49.png)

○ Go to Endpoint on the left and in Default Region paste in
https://<thenameofyourapp>.herokuapp.com/alexa and choose “My development
endpoint is a sub-domain...”

○ Go to Interaction Model -> Intents -> and click Build Model and wait until it succeeds

○ Once you get a message saying it was successful, you’re good!

○ Download the Amazon Alexa app on your phone and go through all the setup

○ Sign in with the same amazon account you created earlier

○ Go to More -> Skills & Games -> Your Skills -> Dev -> and click on your skill

○ Click “Enable to use”

○ Say to Alexa “open -” and then the invocation you came up with. Then ask your
questions! It should call through to your heroku app.

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2020-28-41.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2020-39-51.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2020-41-10.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2020-42-29.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2020-42-47.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2020-45-44.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2020-46-19.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2020-46-38.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2020-46-59.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2020-47-24.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2020-57-29.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2020-58-11.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2021-01-05.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2021-36-41.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2021-37-28.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2021-56-03.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2021-56-29.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2021-56-47.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2021-59-36.png)

● Double check that the project compiles and everything works

● Stage your changes: git add .

● Commit your changes: git commit -m “write a good commit message here”

● Push your commit: git push -u origin assignment6

● Push your changes to heroku: git push heroku assignment6:main

● Run the generateAssignmentFile gradle task

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2021-59-59.png)

![p](https://github.com/bell-kevin/cs3230summer2024davidHortonHomework6/blob/main/screenshots/Screenshot%20from%202024-06-13%2021-59-36.png)

● Upload the submitToCanvas.asn file to Canvas

Here’s the rubric for how the 30 total points are divvied up:

Points Item

5 The project compiles

10 The two methods in HttpCommunicator return a generic type and have a
Class argument of that same generic type

5 You have another class called MetricsRecorder (or something like that)
which creates a Metric and formats everything in a way the
HttpCommunicator expects. It should have a method where you can pass it
the eventName for the Metric.

5 The MetricsRecorder (or whatever you called it) should get called in at least
a couple different places in your application

5 When I run your code it should work correctly and I should see metrics
coming into my API and getting saved


--------------------------------------------------------------------------------------------------------------------------
== We're Using GitHub Under Protest ==

This project is currently hosted on GitHub.  This is not ideal; GitHub is a
proprietary, trade-secret system that is not Free and Open Souce Software
(FOSS).  We are deeply concerned about using a proprietary system like GitHub
to develop our FOSS project. I have a [website](https://bellKevin.me) where the
project contributors are actively discussing how we can move away from GitHub
in the long term.  We urge you to read about the [Give up GitHub](https://GiveUpGitHub.org) campaign 
from [the Software Freedom Conservancy](https://sfconservancy.org) to understand some of the reasons why GitHub is not 
a good place to host FOSS projects.

If you are a contributor who personally has already quit using GitHub, please
email me at **bellKevin@pm.me** for how to send us contributions without
using GitHub directly.

Any use of this project's code by GitHub Copilot, past or present, is done
without our permission.  We do not consent to GitHub's use of this project's
code in Copilot.

![Logo of the GiveUpGitHub campaign](https://sfconservancy.org/img/GiveUpGitHub.png)

<p align="right">(<a href="#readme-top">back to top</a>)</p>
