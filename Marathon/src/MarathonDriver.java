import java.util.PriorityQueue;

public class MarathonDriver {

	public static void main(String[] args) {
		PriorityQueue<MarathonEntry> queue =
                new PriorityQueue<>(new MarathonEntryComparator());
		
        queue.add(new MarathonEntry("Bob", 120, 25, "USA"));
        queue.add(new MarathonEntry("Jack", 134, 35, "UK"));
        queue.add(new MarathonEntry("Don", 115, 28, "Nepal"));
        queue.add(new MarathonEntry("Ethan", 118, 22, "USA"));
        queue.add(new MarathonEntry("Fatima", 130, 27, "UAE"));
        queue.add(new MarathonEntry("George", 122, 29, "Australia"));
        queue.add(new MarathonEntry("Hiro", 118, 24, "Japan"));
        queue.add(new MarathonEntry("Isabella", 119, 26, "Italy"));
        queue.add(new MarathonEntry("Jack", 140, 35, "Ireland"));
        queue.add(new MarathonEntry("Saaag", 110, 21, "Nepal"));
        queue.add(new MarathonEntry("Mula", 110, 22, "Kenya"));
        
        System.out.println("\nMarathon Results:");
        System.out.println("-----------------------------------------------------");
        System.out.printf("%-18s %-15s %-10s %-10s%n",
                "Runner Name", "Time (min)", "Age", "Country");
        System.out.println("-----------------------------------------------------");

 
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }

        System.out.println("-----------------------------------------------------");

	}

}
