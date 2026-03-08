
import java.util.*;

public class CafeteriaLineManager {
    private static ArrayDeque<String> queue = new ArrayDeque<>();
    private static HashMap<String, Integer> arrivalTimes = new HashMap<>();
    private static HashSet<String> served = new HashSet<>();
    private static int time = 0, servedCount = 0, totalWait = 0, maxSize = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" CAFETERIA LINE MANAGER ");
        printHelp();
        while (true) {
            System.out.print("\n> ");
            String[] parts = sc.nextLine().trim().split("\\s+");
            if (parts.length == 0) continue;
            String cmd = parts[0].toUpperCase();
            try {
                switch (cmd) {
                    case "HELP" -> printHelp();
                    case "ARRIVE" -> handleArrive(parts);
                    case "VIP_ARRIVE" -> handleVipArrive(parts);
                    case "SERVE" -> handleServe();
                    case "LEAVE" -> handleLeave(parts);
                    case "PEEK" -> handlePeek();
                    case "SIZE" -> System.out.println("Size: " + queue.size());
                    case "PRINT" -> printQueue();
                    case "TICK" -> handleTick(parts);
                    case "STATS" -> printStats();
                    case "EXIT" -> { System.out.println("Goodbye"); return; }
                    default -> System.out.println("Unknown command. Type HELP");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    private static void printHelp() {
        System.out.println("""
            Commands:
              HELP                - Show this menu
              ARRIVE <Aliya>       - Student joins back of line
              VIP_ARRIVE <Amir>   - VIP joins front
              SERVE               - Serve front student
              LEAVE <Dana>        - Student leaves
              PEEK                - Show next student
              SIZE                - Show line size
              PRINT               - Print entire line
              TICK <7 minutes>      - Advance time
              STATS               - Show statistics
              EXIT                - Exit program
            """);
    }
    private static void handleArrive(String[] parts) {
        if (parts.length < 2) throw new IllegalArgumentException("Usage: ARRIVE <Aliya>");
        String name = parts[1];
        if (name.isEmpty() || name.contains(" "))
            throw new IllegalArgumentException("Invalid name");
        if (arrivalTimes.containsKey(name) || served.contains(name))
            throw new IllegalArgumentException("Name already in system");
        queue.addLast(name);
        arrivalTimes.put(name, time);
        maxSize = Math.max(maxSize, queue.size());
        System.out.println(name + " arrived at time " + time + ". Size: " + queue.size());
    }
    private static void handleVipArrive(String[] parts) {
        if (parts.length < 2) throw new IllegalArgumentException("Usage: VIP_ARRIVE <Amir>");
        String name = parts[1];
        if (name.isEmpty() || name.contains(" "))
            throw new IllegalArgumentException("Invalid name");if (arrivalTimes.containsKey(name) || served.contains(name))
            throw new IllegalArgumentException("Name already in system");
            queue.addFirst(name);
            arrivalTimes.put(name, time);
            maxSize = Math.max(maxSize, queue.size());
        System.out.println("VIP " + name + " arrived at front. Size: " + queue.size());
    }
    private static void handleServe() {
        if (queue.isEmpty()) throw new IllegalStateException("No one to serve");
        String student = queue.removeFirst();
        int wait = time - arrivalTimes.remove(student);
        servedCount++;
        totalWait += wait;
        served.add(student);
        System.out.println("Served: " + student + " (waited " + wait + " min)");
    }
    private static void handleLeave(String[] parts) {
        if (parts.length < 2) throw new IllegalArgumentException("Usage: LEAVE <Dana>");
        String name = parts[1];
        if (!queue.contains(name))
            throw new IllegalArgumentException("Not found in line");
        queue.removeFirstOccurrence(name);
        arrivalTimes.remove(name);
        System.out.println(name + " left. Size: " + queue.size());
    }
    private static void handlePeek() {
        if (queue.isEmpty()) System.out.println("Line empty");
        else System.out.println("Next: " + queue.peekFirst());
    }
    private static void printQueue() {
        if (queue.isEmpty()) {
            System.out.println("Line empty");
            return;
        }
        System.out.println("Queue: " + queue);
    }
    private static void handleTick(String[] parts) {
        if (parts.length < 2) throw new IllegalArgumentException("Usage: TICK <7 minutes>");
        int minutes = Integer.parseInt(parts[1]);
        if (minutes < 0) throw new IllegalArgumentException("Minutes cannot be negative");
        time += minutes;
        System.out.println("Time: " + time);
    }
    private static void printStats() {
        double avg = servedCount > 0 ? (double) totalWait / servedCount : 0.0;
        System.out.printf("""
                STATS 
            Served: %d
            Avg wait: %.2f min
            Max size: %d
            Current size: %d
            Current time: %d
            """, servedCount, avg, maxSize, queue.size(), time);
    }
}