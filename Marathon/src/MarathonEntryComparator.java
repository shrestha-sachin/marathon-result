import java.util.Comparator;

public class MarathonEntryComparator implements Comparator<MarathonEntry>{
	
	public int compare(MarathonEntry A, MarathonEntry B) {
		if (A.getCompletionTime() != B.getCompletionTime()) {
			return A.getCompletionTime() - B.getCompletionTime();
		}
		
		if (A.getAge() != B.getAge()) {
			return A.getAge() - B.getAge();
		}
		
		return A.getRunnerName().compareToIgnoreCase(B.getRunnerName());
		
	}

}
