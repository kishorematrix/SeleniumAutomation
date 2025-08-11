package com.tmb.utils;

import static io.restassured.RestAssured.given;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;

import com.tmb.enums.ConfigProperties;

import io.restassured.response.Response;

/**
 * Utility class to send test execution details to Elasticsearch.
 * Stores execution time in IST (Asia/Kolkata) timezone.
 * 
 * @author Kishore Kuttappan
 * @version 1.1
 * @since 21-Jan-2025
 */
public class ELKUtils {

    /**
     * Private constructor to prevent instantiation.
     */
    private ELKUtils() {}

    /**
     * Sends test execution details to Elasticsearch.
     * Converts time to IST before storing.
     *
     * @param testname The name of the test case.
     * @param status   The result status ("pass" or "fail").
     */
    public static void sendDetailsToElk(String testname, String status) {

        if (PropertyUtils.get(ConfigProperties.SENDRESULTTOELK).equalsIgnoreCase("yes")) {
            Map<String, String> map = new HashMap<>();
            map.put("testName", testname);
            map.put("status", status);

            // Convert to IST time
            ZonedDateTime istTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
            String formattedTime = istTime.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
            map.put("executionTime", formattedTime);

            // Send to Elasticsearch
            Response response = given()
                    .auth().basic("elastic", "elastic") // Optional: if your cluster is secured
                    .header("Content-Type", "application/json")
                    .log().all()
                    .body(map)
                    .post(PropertyUtils.get(ConfigProperties.ELASTICURL));

            Assert.assertEquals(response.statusCode(), 201, "Failed to send data to ELK");

            response.prettyPrint();
        }
    }
}
