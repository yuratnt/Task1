package org.tnt;

import org.openjdk.jmh.annotations.*;

import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


@State(Scope.Thread)
public class BenchmarkRunner {
    String testString;
    String resultString;


    @Setup
    public void setup() {
        this.testString = "ggfdsgfsgfdsgf\ndsgfdsgfsgfhjhlkhkj;lhfgjhg\ngfgfdgfdgfdgfdgfd[]{}gfdgfdgfddgfdgfdgfdgfdgfdgfdgadjfohrfvnjknjxvnkdfs8778943y2rhrnjgfjksdfhnfgjkfdsy89743r843{}ur434r3{}vgfdgfdndjkgnfdjkgnfjdkngjfkdngjfkdgnjfdkn{}jkngjfkd\"njkgf][ndjgkfndjkgnfdjk\"gnjkfdnjk";
        this.resultString = "ggfdsgfsgfdsgfdsgfdsgfsgfhjhlkhkj;lhfgjhggfgfdgfdgfdgfdgfd{}{}gfdgfdgfddgfdgfdgfdgfdgfdgfdgadjfohrfvnjknjxvnkdfs8778943y2rhrnjgfjksdfhnfgjkfdsy89743r843{}ur434r3{}vgfdgfdndjkgnfdjkgnfjdkngjfkdngjfkdgnjfdkn{}jkngjfkd'njkgf][ndjgkfndjkgnfdjk'gnjkfdnjk";
    }

    @Benchmark
    @BenchmarkMode(Mode.Throughput)
    @OutputTimeUnit(TimeUnit.MILLISECONDS)
    @Warmup(iterations = 3, time = 1, timeUnit = TimeUnit.SECONDS)
    @Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
    @Fork(value = 2, warmups = 1)
    @Threads(4)
    public String test() {
        testString = testString.replace("[]", "{}");
        testString = replace(testString);
        System.out.println(testString);

        if (resultString.equals(testString)) {
            return testString;
        }
        return null;
    }

    private static String replace(String input) {
        StringBuilder sb = new StringBuilder(input.length());
        char[] chars = input.toCharArray();

        for (char c : chars) {
            if (c == '"') {
                sb.append('\'');
            } else if (c != '\n') {
                sb.append(c);
            }
        }

        return sb.toString().replace("[]", "{}");
    }
}