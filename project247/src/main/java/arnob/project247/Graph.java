
package arnob.project247;


import java.util.*;

public class Graph {

    private Map<String, Map<String, Integer>> vertices = new HashMap<>();

    public void addVertex(String name) {
        vertices.put(name, new HashMap<>());
    }

    public void addEdge(String source, String destination, int weight) {
        vertices.computeIfAbsent(source, k -> new HashMap<>());
        vertices.computeIfAbsent(destination, k -> new HashMap<>());
        vertices.get(source).put(destination, weight);
        vertices.get(destination).put(source, weight);
    }

    public String searchPlaces(String query) {   //kmp
        List<String> matchedPlaces = new ArrayList<>();

        for (String place : vertices.keySet()) {
            if (kmpSearch(place.toUpperCase(), query.toUpperCase())) {
                matchedPlaces.add(place);
            }
        }

        if (!matchedPlaces.isEmpty()) {
            System.out.println("Matched places:");
            for (int i = 0; i < matchedPlaces.size(); i++) {
                System.out.println((i + 1) + ". " + matchedPlaces.get(i));
            }

            Scanner scanner = new Scanner(System.in);
            System.out.print("Select a place (enter the number): ");
            int choice = scanner.nextInt();

            if (choice >= 1 && choice <= matchedPlaces.size()) {
                return matchedPlaces.get(choice - 1);
            } else {
                System.out.println("Invalid choice. Defaulting to the first vertex.");
                return matchedPlaces.get(0);
            }
        } else {
            System.out.println("No places found matching the query: " + query);
            return null;
        }
    }

    public void showNearbyPlaces(String vertex) {
        Map<String, Integer> distances = calculateDistances(vertex);

        System.out.println("Nearby places from " + vertex + ":");
        for (Map.Entry<String, Integer> entry : distances.entrySet()) {
            if (!entry.getKey().equals(vertex) && entry.getValue() <= 5) {
                System.out.println("- " + entry.getKey() + " (Total distance: km" + entry.getValue() + ")");
            }
        }
    }

    public void showNearbyPlaces(String vertex, int radius) {
        Map<String, Integer> distances = calculateDistances(vertex);

        System.out.println("Places in radius of " + radius + " km from " + vertex + ":");
        for (Map.Entry<String, Integer> entry : distances.entrySet()) {
            if (!entry.getKey().equals(vertex) && entry.getValue() <= radius) {
                System.out.println("- " + entry.getKey() + " (Total distance: km" + entry.getValue() + ")");
            }
        }
    }

    private Map<String, Integer> calculateDistances(String start) {   //dijkstra
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        PriorityQueue<String> queue = new PriorityQueue<>(Comparator.comparingInt(distances::get));

        distances.put(start, 0);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            for (Map.Entry<String, Integer> neighborEntry : vertices.get(current).entrySet()) {
                String neighbor = neighborEntry.getKey();
                int newDistance = distances.get(current) + neighborEntry.getValue();

                if (!distances.containsKey(neighbor) || newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    previous.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }

        return distances;
    }

    private boolean kmpSearch(String text, String pattern) {    //kmp
        int[] lps = computeLPSArray(pattern);
        int i = 0;
        int j = 0;

        while (i < text.length()) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            if (j == pattern.length()) {
                return true;
            } else if (i < text.length() && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return false;
    }

    private int[] computeLPSArray(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0;
        int i = 1;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }

    public int calculateTotalDistance(String start, String end) {   //Floyed-warshar
        Map<String, Map<String, Integer>> distanceMatrix = new HashMap<>(vertices);

        for (String intermediate : vertices.keySet()) {
            for (String source : vertices.keySet()) {
                for (String destination : vertices.keySet()) {
                    if (distanceMatrix.get(source).containsKey(intermediate) &&
                        distanceMatrix.get(intermediate).containsKey(destination)) {

                        int newDistance = distanceMatrix.get(source).get(intermediate)
                                + distanceMatrix.get(intermediate).get(destination);

                        if (!distanceMatrix.get(source).containsKey(destination)
                                || newDistance < distanceMatrix.get(source).get(destination)) {
                            distanceMatrix.get(source).put(destination, newDistance);
                        }
                    }
                }
            }
        }

        if (!distanceMatrix.containsKey(start) || !distanceMatrix.get(start).containsKey(end)) {
            System.out.println("The destination place is not reachable from the starting place.");
            return -1;
        }

        return distanceMatrix.get(start).get(end);
    }

    public String showPlaces() {
        List<String> sortedPlaces = new ArrayList<>(vertices.keySet());
        mergeSort(sortedPlaces);

        for (int i = 0; i < sortedPlaces.size(); i++) {
            System.out.println((i + 1) + ". " + sortedPlaces.get(i));
        }

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        if (choice >= 1 && choice <= sortedPlaces.size()) {
            return sortedPlaces.get(choice - 1);
        } else {
            System.out.println("Invalid choice. Defaulting to the first place.");
            return sortedPlaces.get(0);
        }
    }

    private void mergeSort(List<String> inputList) {  //merge sort
        if (inputList.size() > 1) {
            int middle = inputList.size() / 2;

            List<String> left = new ArrayList<>(inputList.subList(0, middle));
            List<String> right = new ArrayList<>(inputList.subList(middle, inputList.size()));

            mergeSort(left);
            mergeSort(right);

            merge(inputList, left, right);
        }
    }

    private void merge(List<String> result, List<String> left, List<String> right) {
        int leftIndex = 0;
        int rightIndex = 0;
        int resultIndex = 0;

        while (leftIndex < left.size() && rightIndex < right.size()) {
            if (left.get(leftIndex).compareTo(right.get(rightIndex)) < 0) {
                result.set(resultIndex++, left.get(leftIndex++));
            } else {
                result.set(resultIndex++, right.get(rightIndex++));
            }
        }

        while (leftIndex < left.size()) {
            result.set(resultIndex++, left.get(leftIndex++));
        }

        while (rightIndex < right.size()) {
            result.set(resultIndex++, right.get(rightIndex++));
        }
    }

    public void findShortestPath(String start, String end) {
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        PriorityQueue<String> queue = new PriorityQueue<>(Comparator.comparingInt(distances::get));

        distances.put(start, 0);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            for (Map.Entry<String, Integer> neighborEntry : vertices.get(current).entrySet()) {
                String neighbor = neighborEntry.getKey();
                int newDistance = distances.get(current) + neighborEntry.getValue();

                if (!distances.containsKey(neighbor) || newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    previous.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }

        if (!distances.containsKey(end)) {
            System.out.println("No path found.");
            return;
        }

        List<String> path = new ArrayList<>();
        for (String at = end; at != null; at = previous.get(at)) {
            path.add(at);
        }

        Collections.reverse(path);
        System.out.println("Shortest path: " + String.join(" -> ", path));
        System.out.println("Total distance: " + distances.get(end));
    }
}

