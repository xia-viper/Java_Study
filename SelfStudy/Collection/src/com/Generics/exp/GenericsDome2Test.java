package com.Generics.exp;

public class GenericsDome2Test {
    public static void main(String[] args) {
        GenericsDome2<String> g = new GenericsDome2<>();
        g.add("hello");
        g.add("world");
        System.out.println(g);

        GenericsDome2<Integer> g2 = new GenericsDome2<>();
        g2.add(1);
        g2.add(2);
        g2.add(3);
        int i = g2.get(2);
        System.out.println(i);
    }
}