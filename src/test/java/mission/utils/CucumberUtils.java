package mission.utils;

import io.cucumber.datatable.DataTable;
import mission.BasePage;
import mission.LoadProp;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class CucumberUtils extends BasePage {



    private static final int TIMEOUT = Integer.parseInt(LoadProp.getProperty("polling.timeout"));
    private static final int POLLING_INTERVAL = Integer.parseInt(LoadProp.getProperty("polling.interval"));


    public static Map<String, String> convertCucumberDataTable( DataTable dataTable) {

        Map<String, String> data = new HashMap<>();

        List<List<String>> rows = dataTable.asLists(String.class);

        for (List<String> row : rows) {

            String key = row.get(0);
            String value = row.get(1);

            data.put(key, value);
        }

        return data;
    }

}