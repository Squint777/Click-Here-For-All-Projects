package com.squin.graph;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();
        graph.addEdge(1, 0);
        graph.addEdge(3, 3);
        graph.addEdge(3, 2);
        graph.addEdge(2, 4);
        System.out.println(graph.isComplete());
    }

}