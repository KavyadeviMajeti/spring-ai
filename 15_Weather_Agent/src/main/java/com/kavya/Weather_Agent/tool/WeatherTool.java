package com.kavya.Weather_Agent.tool;


import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class WeatherTool {

    @Autowired
    private RestClient restClient;

    @Value("${app.weather.api-key}")
    private String weatherApiKey;

    @Tool(description="Get weather information of given city")
    public String getWeather(@ToolParam(description = "city of which we want to get weather information") String city){

        //external api use chesi we get current weather information of that city
        //weatherapi.com webstie->register->login->api key come
        //in dashborad-> API explorer->show response ->returns to what end point we should do request (copy it) =>http://api.weatherapi.com/v1/current.json?key=&q=London&aqi=no
        //if you want changes you can change them in form ->show resposne ->endpoint created a/c to you
        //Endpoint may differ,but the base url always same ie http://api.weatherapi.com/v1

        //to make call external api endpoint in SB:
        //1.REST CLIENT 2.WEB CLIENT 3.REST TEMPLATE 4.HTTP SERVER CLIENTS 5.JAVAS HTTP CLIENT

//        //What to use what type:
//        1. RestClient — synchronous, blocking HTTP requests.
//        2. WebClient — supports non-blocking and reactive HTTP requests.
//        3. RestTemplate — the older synchronous HTTP client.
//        4. HTTP Service Clients — declarative interfaces that Spring implements for you.
//        5. Java's HttpClient — the HTTP client provided by the Java standard library.


        //website->swaggerTool ->in it we can request methos?name?response? ani details untayi
        //base url -> https://api.weatherapi.com/v1
        //restclient use chesi manam external api endpoint ki request pampistunnam
        //get()->request method ,we buidling the uri() a/c to that mentioned in the swaaggger docs of that webiste
        //In the swagger docs -> we can see that for that request we get resposne as
        //{
        //  "location": {
        //    "name": "New York",
        //    "region": "New York",
        //    "country": "United States of America",
        //    "lat": 40.71, .......

        //NOTE:key is always type string but value is of diff data types,so to hold all types of values we use Object type {parent of all teypes

       var response= restClient.get()
                .uri(
                        builder ->builder.path("/current.json")
                                .queryParam("key",weatherApiKey)
                                .queryParam("q",city)
                                .build()

                )
               .retrieve()
               .body(new ParameterizedTypeReference<Map<String,Object>>(){});


        if (response == null) {
            throw new IllegalStateException(
                    "WeatherAPI returned an empty response");
        }

       return response.toString();

    }



}
