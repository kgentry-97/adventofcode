package com.mypackage;


import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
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

        // Sort entries by count (highest first) and take the top three
        List<Map.Entry<Integer, Integer>> topThree = map.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .toList();

        long product = 1;
        for (Map.Entry<Integer, Integer> e : topThree) {
            product *= e.getKey();
        }
        System.out.println(product);


    }

}

