package Chapter_6.GraphList;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GraphList {
    private Map<Integer, List<Integer>> adjList;

    public GraphList() {
        adjList = new HashMap<>();
    }


    public void addVertices(int value) {
        adjList.putIfAbsent(value, new ArrayList<>());
    }
    public void removeEdge(int src, int dest) {
        if (adjList.containsKey(src)) {
                adjList.get(src).remove(Integer.valueOf(dest));
        }
        if (adjList.containsKey(dest)) {
                adjList.get(dest).remove(Integer.valueOf(src));
        }


    }
    public void addEdge(int src, int dest) {
        if (adjList.containsKey(src) && adjList.containsKey(dest)) {
            adjList.get(src).add(dest);
            adjList.get(dest).add(src);
        } else {
            System.out.println("src are dest not valid ");
        }
    }

    public void PrintGraph() {
        for (Map.Entry<Integer, List<Integer>> entry : adjList.entrySet()){
            System.out.println(entry.getKey()+ " >> ");
            for (Integer neigbor :entry.getValue()){
                System.out.println(neigbor + " ");
            }
            System.out.println(" ");
        }
    }
}


