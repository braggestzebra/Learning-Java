package Collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class CountryCapital {
    public static void main(String[] args) {
        //Map<String,String> countryCapital = new HashMap<>(); //<string = key, string = value>
        Map<String,String> countryCapital = new LinkedHashMap<>();
        countryCapital.put("Nepal","Kathmandu");
        countryCapital.put("Japan","Tokyo");
        countryCapital.put("United Kingdom","London");
        countryCapital.put("United States","Washington DC");
        countryCapital.put("India","New Delhi");

        Iterator iterator = countryCapital.entrySet().iterator(); //entryset means whole vlaue ("Nepal","Kathmandu")
        while (iterator.hasNext()) {
            Map.Entry entry = (Map.Entry)iterator.next();
            //Map.Entry = It's an object representing one entry (key-value pair) in the map.
            System.out.println(entry.getKey() + " " + entry.getValue()); //getkey will provide the key
            //getvalue will provide the value
        }
        System.out.println(countryCapital.values());
        System.out.println(countryCapital.keySet());
        System.out.println(countryCapital.keySet().contains("China"));

        //System.out.println(countryCapital.entrySet());
        System.out.println(countryCapital.size());
    }
}
