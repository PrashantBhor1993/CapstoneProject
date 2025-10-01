package com.automation.nse.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

public class StockTestData {
    public String stockName;
    public double expectedCurrentPrice;
    public double expected52WeekHigh;
    public double expected52WeekLow;

    public static StockTestData load(String filePath) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(new File(filePath), StockTestData.class);
    }
}
