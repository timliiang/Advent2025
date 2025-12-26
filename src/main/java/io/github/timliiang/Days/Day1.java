package io.github.timliiang.Days;

import io.github.timliiang.Base;
import java.util.ArrayList;
import java.util.Arrays;

public class Day1 extends Base<ArrayList<String>> {

    protected void processInput() {
        this.processed = new ArrayList<>();
        this.processed.addAll(Arrays.asList(this.input.split("\n")));
    }

    protected void part1() {
        int zeros = 0;
        int pointing = 50;
        for (String line : processed) {
            int move = Integer.parseInt(line.substring(1));
            if (line.charAt(0) == 'L') {
                pointing = ((pointing - move) % 100 + 100) % 100;
            } else {
                pointing = (pointing + move) % 100;
            }

            // Check if zero
            if (pointing == 0) ++zeros;
        }

        System.out.println(zeros);
    }

    protected void part2() {
        int zeros = 0;
        int pointing = 50;
        for (String line : processed) {
            int move = Integer.parseInt(line.substring(1));
            if (line.charAt(0) == 'L') {
                int temp = (pointing == 0) ? 100 : pointing;
                if (move >= temp) {
                    zeros += 1 + (move - temp) / 100;
                }

                pointing = ((pointing - move) % 100 + 100) % 100;
            } else {
                zeros += (pointing + move) / 100;
                pointing = (pointing + move) % 100;
            }
        }

        System.out.println(zeros);
    }

}
