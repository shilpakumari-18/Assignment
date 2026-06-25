package testdata;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class SearchTestData {

    public static List<String> getSearchInputs() {

        return Arrays.asList(

                "coffee",

                "restaurant",

                "pizza",

                "dhaba",

                "Banks"

        );
    
    }

    
    public static String getRandomInput() {

        List<String> data = getSearchInputs();

        return data.get(new Random().nextInt(data.size()));

    }
}

    


    

