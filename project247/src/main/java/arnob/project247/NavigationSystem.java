
package arnob.project247;

import java.util.Scanner;


public class NavigationSystem {
     public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            Graph graph = new Graph();

            graph.addVertex("Agargaon");
            graph.addVertex("Shewrapara");
            graph.addVertex("Kazipara");
            graph.addVertex("Mirpur1");
            graph.addVertex("Mirpur10");
            graph.addVertex("Mohakhali");
            graph.addVertex("Rampura");
            graph.addVertex("NotunBazar");
            graph.addVertex("Kuril");
            graph.addVertex("Nikunja");
            graph.addVertex("Bashundhara");
            graph.addVertex("Mirpur12");

            graph.addEdge("Agargaon", "Shewrapara", 7);
            graph.addEdge("Kazipara", "Shewrapara", 2);
            graph.addEdge("Shewrapara", "Kuril", 28);
            graph.addEdge("Kazipara", "Mirpur10", 4);
            graph.addEdge("Mirpur10", "Mirpur1", 5);
            graph.addEdge("Mirpur10", "Mirpur12", 6);
            graph.addEdge("Mohakhali", "Mirpur10", 22);
            graph.addEdge("Kazipara", "Mirpur1", 15);
            graph.addEdge("Agargaon", "Rampura", 10);
            graph.addEdge("Rampura", "NotunBazar", 6);
            graph.addEdge("NotunBazar", "Bashundhara", 4);
            graph.addEdge("Mohakhali", "Bashundhara", 20);
            graph.addEdge("Kuril", "Bashundhara", 5);
            graph.addEdge("Mohakhali", "Agargaon", 11);
            graph.addEdge("Mohakhali", "Rampura", 13);
            graph.addEdge("Mirpur12", "Kuril", 9);
            graph.addEdge("Mirpur12", "Nikunja", 13);
            graph.addEdge("Kuril", "Nikunja", 12);
            graph.addEdge("Kuril", "Tcb", 4);
            graph.addEdge("Tcb", "Mirpur12", 4);
            

            while (true) {
                System.out.println("------------------------------");
                System.out.println("Welcome to Navigation System App");
                System.out.println("1. Directions");
                System.out.println("2. Directions with shown places");
                System.out.println("3. Show nearby places");
                System.out.println("4. Show places in a certain radius");
                System.out.println("5. Exit");
                System.out.println("Enter you Choice:");
                

                int n = sc.nextInt();

                if (n == 1) {
                    System.out.print("Enter your current location: ");
                    String selectedVertex = graph.searchPlaces(sc.next());
                    System.out.print("Enter your destination: ");
                    String destinationVertex = graph.searchPlaces(sc.next());

                    graph.findShortestPath(selectedVertex, destinationVertex);
                    System.out.println("\nTotal distance: " +
                            graph.calculateTotalDistance(selectedVertex, destinationVertex) + " km\n");
                }

                if (n == 2) {
                    System.out.println("Choose your current location: ");
                    System.out.println("Enter: ");
                    String selectedVertex = graph.showPlaces();
                    System.out.println("Choose your destination: ");
                    System.out.println("Enter:");
                    String destinationVertex = graph.showPlaces();

                    graph.findShortestPath(selectedVertex, destinationVertex);
                    System.out.println("\nTotal distance: " +
                            graph.calculateTotalDistance(selectedVertex, destinationVertex) + " km\n");
                }

                if (n == 3) {
                    String vertex = graph.showPlaces();
                    graph.showNearbyPlaces(vertex);
                }

                if (n == 4) {
                    String vertex = graph.showPlaces();
                    System.out.print("Enter the radius: ");
                    int radius = sc.nextInt();
                    graph.showNearbyPlaces(vertex, radius);
                }

                if (n == 5) {
                    System.exit(0);
                }
            }
        }
    }
}
    

