package com.dsaj.problems.leetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

import com.dsaj.concepts.dsa.utils.ArrayUtils;
import com.dsaj.concepts.dsa.utils.SystemUtils;

class LC22GenerateParenthesesSolution {
    private void generateParenthesisHelper(List<String> result, int n1, int n2, int target, StringBuilder currentString) {
        
        if(currentString.length() == 2*target) {
            result.add(currentString.toString());
            return;
        }

        if (n2 <= n1 && n1 < target) {
            generateParenthesisHelper(result, n1 + 1, n2, target, currentString.append("("));
            currentString.setLength(currentString.length() - 1);
        }

        if(n2 < n1) {
            generateParenthesisHelper(result, n1, n2 + 1, target, currentString.append(")"));
            currentString.setLength(currentString.length() - 1);
        }
    }

    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        generateParenthesisHelper(result, 0, 0, n, new StringBuilder());
        return result;
    }
}

public class LC22GenerateParentheses {
    public static void main(String[] args) {
        LC22GenerateParenthesesSolution solution = new LC22GenerateParenthesesSolution();

        int n = SystemUtils.takeIntInput("Enter value of n: ");

        List<String> list = solution.generateParenthesis(n);

        ArrayUtils.printList(list);
    }
}
