package com.udacity.timezones.service;

import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TimeZoneServiceTest {

    private static WireMockServer wireMockServer;

    @BeforeAll
    static void setup() {
        wireMockServer = new WireMockServer(8089);
        wireMockServer.start();

        configureFor("localhost", 8089);
    }

    @AfterAll
    static void tearDown() {
        wireMockServer.stop();
    }

    @Test
    void getAvailableTimezoneText_returnsExpectedResult() {

stubFor(get(urlEqualTo("/api/timezone/Europe"))
        .willReturn(aResponse()
                .withStatus(200)
                .withHeader("Content-Type", "application/json")
                .withBody("[\"London\",\"Paris\",\"Berlin\"]")));
        TimeZoneService service =
                new TimeZoneService("http://localhost:8089/");

        String result = service.getAvailableTimezoneText("Europe");

        assertEquals(
                "Available timezones in Europe are London, Paris, Berlin.",
                result
        );
    }
}
