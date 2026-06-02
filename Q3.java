import java.util.*;

public class RazorpayCycleDemo {

    static Map<String,List<String>> graph =
            new HashMap<>();

    static Set<String> visited =
            new HashSet<>();

    static Set<String> stack =
            new HashSet<>();

    static boolean dfs(String node) {

        visited.add(node);
        stack.add(node);

        for(String next :
                graph.getOrDefault(node,new ArrayList<>())) {

            if(!visited.contains(next)) {

                if(dfs(next))
                    return true;
            }
            else if(stack.contains(next)) {

                System.out.println(
                        "Cycle Found : "
                                + node + " -> " + next);

                return true;
            }
        }

        stack.remove(node);
        return false;
    }

    public static void main(String[] args) {

        graph.put("gateway",
                Arrays.asList("admin-ui","customer-ui"));

        graph.put("admin-ui",
                Arrays.asList("payments"));

        graph.put("payments",
                Arrays.asList("fraud"));

        graph.put("fraud",
                Arrays.asList("notify"));

        graph.put("notify",
                Arrays.asList("gateway"));

        boolean cycle = dfs("gateway");

        if(cycle)
            System.out.println("Build Failed");
        else
            System.out.println("Topological Sort Possible");
    }
}