package com.squin.graph;

public class Graph {
    int[][] adjacencyMatrix = new int[5][5];
    Boolean[] visited = new Boolean[5];

    public void addEdge(int from, int to) {
        adjacencyMatrix[from][to] = 1;
    }

    public void DisplayNumberofVertices() {
        System.out.println(adjacencyMatrix.length);
    }

    public void displayInDegreeOfAllVertices() {
        for (int to = 0; to < 5; to++) {
            System.out.print(to + " - { ");
            for (int from = 0; from < 5; from++) {
                if (adjacencyMatrix[from][to] == 1) {
                    System.out.print(from + " ");
                }
            }
            System.out.print("} \n");
        }
    }

    public void displayOutDegreeOfAllVertices() {
        for (int from = 0; from < 5; from++) {
            System.out.print(from + " - { ");
            for (int to = 0; to < 5; to++) {
                if (adjacencyMatrix[from][to] == 1) {
                    System.out.print(to + " ");
                }
            }
            System.out.print("} \n");
        }
    }

    public void displaySingleVertices() {
        for (int from = 0; from < 5; from++) {
            boolean valid = true;
            for (int to = 0; to < 5; to++) {
                if (adjacencyMatrix[from][to] == 1 || adjacencyMatrix[to][from] == 1)
                    valid = false;
            }
            if (valid)
                System.out.print(from + " ");
        }
        System.out.println();
    }

    public boolean isConnected() {
        for (int i = 0; i < 5; i++) {
            boolean connected = false;
            for (int j = 0; j < 5; j++) {
                if (adjacencyMatrix[i][j] == 1 && i != j) {
                    connected = true;
                    break;
                }
            }
            if (!connected) {
                return false;
            }
        }
        return true;
    }

    public boolean isComplete() {
        for (int i = 0; i < 5; i++) {
            boolean connected = true;
            for (int j = 0; j < 5; j++) {
                if ((adjacencyMatrix[i][j] != 1 || adjacencyMatrix[j][i] != 1) && i != j) {
                    connected = false;
                    break;
                }
            }
            if (!connected) {
                return false;
            }
        }
        return true;

    }

    public void displaySourceVertices() {
        for (int from = 0; from < 5; from++) {
            boolean out = false;
            boolean in = false;
            for (int to = 0; to < 5; to++) {
                if (adjacencyMatrix[from][to] == 1 && to != from)
                    out = true;
                if (adjacencyMatrix[to][from] == 1 && to != from)
                    in = true;
            }
            if (!in && out)
                System.out.print(from + " ");
        }
        System.out.println();
    }

    public void displaySinkVertices() {
        for (int from = 0; from < 5; from++) {
            boolean out = false;
            boolean in = false;
            for (int to = 0; to < 5; to++) {
                if (adjacencyMatrix[from][to] == 1 && to != from)
                    out = true;
                if (adjacencyMatrix[to][from] == 1 && to != from)
                    in = true;
            }
            if (in && !out)
                System.out.print(from + " ");
        }
        System.out.println();
    }

    public void DFS(int index){
        if(visited[index] == true)
            return;
        visited[index] = true;
        for(int to = 0; to < 5; to++){
            if(adjacencyMatrix[index][to] == 1){
                DFS(to);
            }
        }
    }

    public void BFS(int index){
        DoubleLinkedList<Integer> queue = new DoubleLinkedList<Integer>();
        queue.insertLast(index);
        visited[index] = true;
        while(queue.count != 0){
            int front = queue.head.data;
            for(int to = 0; to < 5; to++){
                if(adjacencyMatrix[front][to] == 1 && !visited[to]){
                    queue.insertLast(to);
                    visited[to] = true;
                }
            }
            queue.deleteFirst();
        }
    }

    public int numberOfEdges(){
        int counter = 0;
        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                if(adjacencyMatrix[i][j] == 1){
                    counter++;
                }
            }
        }
        return counter;
    }
    

}
