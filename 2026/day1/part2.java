package com.mypackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        int[] input;
        try (InputStream in = Main.class.getResourceAsStream("/testinput1.txt");
             BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {
            input = reader.lines()
                    .map(String::trim)
                    .filter(line -> !line.isEmpty())
                    .mapToInt(Integer::parseInt)
                    .toArray();
        }
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : input) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Sort entries by count (lowest first) and take the bottom three
        List<Map.Entry<Integer, Integer>> bottomThree = map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .toList();

        long product = 1;
        for (Map.Entry<Integer, Integer> e : bottomThree) {
            product *= e.getKey();
        }
        System.out.println(product);

    }

}
