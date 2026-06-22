package com.nag.providers;

import com.nag.utils.JsonUtil;
import org.json.JSONArray;
import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "productsData")
    public Object[][] getProductsData() {
        JSONArray data = JsonUtil.getTestData("src/test/resources/test-data.json");

        Object[][] testData = new Object[data.length()][1];

        for (int i = 0; i < data.length(); i++) {
            testData[i][0] = data.getJSONObject(i);
        }

        return testData;
    }
}
