package com.shashank.journalApp.ApiResponse;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WeatherResponse {
    private Main main;

    @Getter
    @Setter
    public static class Main{
        public double temp;
        public int pressure;
        public int humidity;
        @JsonProperty("temp_min")
        public double tempMin;
        @JsonProperty("temp_max")
        public double tempMax;
    }

}
