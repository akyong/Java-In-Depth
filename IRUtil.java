public class IRUtil {

    public static int getFrequencyCount(String term, String doc) {

        //Step 1: Convert both term & doc into lower-case

        //Step 2: Initialize variable frequencyCount to 0

        //Step 3: Initialize variable index with the index position of term in doc. Hint: Use indexOf() method

        //Step 4: If index >= 0 (i.e.., term appears in doc), then go to next step. Else go to last step.

        //Step 5: Increment frequencyCount

        //Step 6: Re-compute doc with the string appearing after term till end of doc. Hint: You can use substring() & length() methods

        //Step 7: Re-compute index with index position of term in the re-computed doc. Go to step 4 to continue processing.

        //Step 8: Return frequencyCount

        return 0;

    }

    public static double termFrequency(String term, String doc) {

        //Step 1: int frequencyCount = getFrequencyCount(term, doc);

        //Step 2: Create variable totalTermCount to hold the total number of terms appearing in doc. Hint: You can use split() with white-space " " as delimiter

        //Step 3: return frequencyCount / totalTermCount. This is the tf formula.
        return 0.0;

    }

}

