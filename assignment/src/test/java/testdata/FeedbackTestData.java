package testdata;

import java.util.Random;

public class FeedbackTestData {

    private static final Random random = new Random();
    public static final String[] VALID_FEEDBACK = {

       "great experience",
       "smooth service",
       "very good service",
       "fully satisfied",
       "excellent quality"
    };

    public static final String[] INVALID_FEEDBACK = {

         "bad experience",
         "very slow service",
         "not satisfied",
         "poor quality",
         "worst experience"
   };

    public static String getRandomValidFeedback() {
         return VALID_FEEDBACK[random.nextInt(VALID_FEEDBACK.length)];

    }

    public static String getRandomInvalidFeedback() {
          return INVALID_FEEDBACK[random.nextInt(INVALID_FEEDBACK.length)];

    }

}