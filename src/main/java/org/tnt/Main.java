package org.tnt;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static String testString = "ggfdsgfsgfdsgf\ndsgfdsgfsgfhjhlkhkj;lhfgjhg\ngfgfdgfdgfdgfdgfd[]{}gfdgfdgfddgfdgfdgfdgfdgfdgfdgadjfohrfvnjknjxvnkdfs8778943y2rhrnjgfjksdfhnfgjkfdsy89743r843{}ur434r3{}vgfdgfdndjkgnfdjkgnfjdkngjfkdngjfkdgnjfdkn{}jkngjfkd\"njkgf][ndjgkfndjkgnfdjk\"gnjkfdnjk";
    public static String resultString = "ggfdsgfsgfdsgfdsgfdsgfsgfhjhlkhkj;lhfgjhggfgfdgfdgfdgfdgfd{}{}gfdgfdgfddgfdgfdgfdgfdgfdgfdgadjfohrfvnjknjxvnkdfs8778943y2rhrnjgfjksdfhnfgjkfdsy89743r843{}ur434r3{}vgfdgfdndjkgnfdjkgnfjdkngjfkdngjfkdgnjfdkn{}jkngjfkd'njkgf][ndjgkfndjkgnfdjk'gnjkfdnjk";

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        System.out.println(test());
    }

    public static String test() {
        testString = replace1();
        testString = replace2();
        testString = replace3();

        if (resultString.equals(testString)) {
            return testString;
        }
        //return testString.replaceAll("\"", "'").replaceAll("\n", "").replace("[]", "{}");
        return null;
    }

    private static String replace1() {
        return testString.replaceAll("\"", "'");
    }
    private static String replace2() {
        return testString.replaceAll("\n", "");
    }
    private static String replace3() {
        return testString.replace("[]", "{}");
    }

}
