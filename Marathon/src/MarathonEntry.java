
public class MarathonEntry {
	private String runnerName;
	private int completionTime;
	private int age;
	private String country;
	
	public MarathonEntry() {
		this.runnerName = "Sachin";
		this.completionTime = 140;
		this.age = 22;
		this.country = "Nepal";
	}
	
	public MarathonEntry(String runnerName, int completeTime, int age, String country) {
		this.runnerName = runnerName;
		this.completionTime = completeTime;
		this.age = age;
		this.country = country;
	}
	
	public String getRunnerName() {
		return runnerName;
	}

	public int getCompletionTime() {
		return completionTime;
	}

	public int getAge() {
		return age;
	}

	public String getCountry() {
		return country;
	}

	public void setRunnerName(String runnerName) {
		this.runnerName = runnerName;
	}

	public void setCompletionTime(int completionTime) {
		this.completionTime = completionTime;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	@Override
    public String toString() {
        return String.format("%-18s %-15d %-10d %-10s",
                runnerName, completionTime, age, country);
    }

}
