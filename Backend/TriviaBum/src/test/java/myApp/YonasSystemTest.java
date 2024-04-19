package myApp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.json.JSONArray;
import org.json.JSONException;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.junit4.SpringRunner;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.boot.test.web.server.LocalServerPort;// SBv3

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//@RunWith(SpringRunner.class)
public class YonasSystemTest {

    @LocalServerPort
    int port = 8080;

    @Before
    public void setUp() {
        RestAssured.port = port;
        RestAssured.baseURI = "http://localhost";
    }

    @Test
    public void friendslistTest() {
        // Send request and receive response
        Response response = RestAssured.given().
                //header("Content-Type", "text/plain").
                //header("charset","utf-8").
                //body("hello").
                        when().
                get("/friends/test");


        // Check status code
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        // Check response body for correct response
        String returnString = response.getBody().asString();
        try {
            JSONArray returnArr = new JSONArray(returnString.split(" "));
            //JSONObject returnObj = returnArr.getJSONObject(returnArr.length()-1);
            assertEquals("ethan", returnArr.get(1));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void totalcorrectTest() throws JSONException {
        // Send request and receive response
        Response response = RestAssured.given().
                //header("Content-Type", "text/plain").
                //header("charset","utf-8").
                //body("").
                        when().
                get("/users/test/totalcorrect");


        // Check status code
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        int num = response.getBody().as(Integer.class);
        assertEquals(116, num);
    }

    @Test
    public void createNewFillBlankQuestionTest() throws JSONException {
        // Send request and receive response
        Response response = RestAssured.given().
                header("Content-Type", "text/plain").
                header("charset", "utf-8").
                body("yes%3Ais this a test").
                when().
                post("/fillblank/create");


        // Check status code
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);
        // Check response body for correct response
        String returnString = response.getBody().asString();
        try {
            JSONArray returnArr = new JSONArray(returnString.split(" "));
            //JSONObject returnObj = returnArr.getJSONObject(returnArr.length()-1);
            assertEquals("{\"message\":\"success\"}", returnArr.get(0));
        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    @Test
    public void deleteExistingMultitpleChoiceQuestion() throws JSONException {
        // Send request and receive response
        Response response = RestAssured.given().
                when().
                delete("/multiplechoicequestion/2");


        // Check status code
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);
        // Check response body for correct response
        String returnString = response.getBody().asString();
        try {
            JSONArray returnArr = new JSONArray(returnString.split(" "));
            //JSONObject returnObj = returnArr.getJSONObject(returnArr.length()-1);
            assertEquals("{\"message\":\"success\"}", returnArr.get(0));
        } catch (JSONException e) {
            e.printStackTrace();
        }

    }
}
