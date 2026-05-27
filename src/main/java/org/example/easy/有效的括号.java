package org.example.easy;

import java.util.Stack;

public class 有效的括号 {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
                continue;
            }
            if (stack.isEmpty()) {
                return false;
            }
            char p = stack.pop();
            switch (c) {
                case ')':
                    if ( p != '(') {
                        return false;
                    }
                    break;
                case ']':
                    if ( p != '[') {
                        return false;
                    }
                    break;
                case '}':
                    if ( p != '{') {
                        return false;
                    }
                    break;
                default:
                    return false;
            }
        }
        if (stack.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        有效的括号 o = new 有效的括号();
        System.out.println(o.isValid("["));
    }
}
