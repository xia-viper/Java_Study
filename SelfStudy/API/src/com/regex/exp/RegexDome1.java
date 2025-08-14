package com.regex.exp;

public class RegexDome1 {
    public static void main(String[] args) {
        System.out.println("a".matches("[abc]"));
        System.out.println("z".matches("[abc]"));
        System.out.println("------------------------");
        System.out.println("a".matches("[^abc]"));
        System.out.println("ab".matches("[abc]"));//false
        System.out.println("ab".matches("[abc][abc]"));//true
        System.out.println("----------------------------");
        System.out.println("a".matches("[a-zA-Z]"));
        System.out.println("aa".matches("[a-zA-Z]"));//false
        System.out.println("aa".matches("[a-zA-Z][a-zA-Z]"));//true
        System.out.println("------------------------------");
        System.out.println("b".matches("[a-z&&[def]]"));//false
        System.out.println("b".matches("[a-z&&[bef]]"));//true
        System.out.println("a".matches("[a-z&&[^bc]]"));//true
        System.out.println("0".matches("[a-z&&[^m-p]]"));//false
    }
}
