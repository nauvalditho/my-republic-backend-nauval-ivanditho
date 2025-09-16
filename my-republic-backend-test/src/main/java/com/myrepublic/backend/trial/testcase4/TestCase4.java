package com.myrepublic.backend.trial.testcase4;

import java.util.ArrayList;
import java.util.List;

public class TestCase4 {
    public List<Integer> arithmeticSequence(int n) {
        List<Integer> result = new ArrayList<>();
        int a = 5;
        int d = 3;
        for (int i = 0; i < n; i++) {
            result.add(a + i * d);
        }
        return result;
    }

    public List<Integer> modifiedFibonacci(int n) {
        List<Integer> result = new ArrayList<>();
        int first = 5;
        int second = 8;
        result.add(first);
        result.add(second);
        for (int i = 3; i <= n; i++) {
            int next = first + second;
            result.add(next);
            first = second;
            second = next;
        }
        return result;
    }

    public List<Integer> squareNumbers(int n) {
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            result.add(i * i);
        }
        return result;
    }
}
