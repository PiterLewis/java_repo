package taskmanager;

public enum Priority {
	HIGH("Alta", 1),
	MEDIUM("Media", 2),
	LOW("Baja", 3);
	
	
	private final String label;
    private final int level;
    
	Priority(String label, int level) {
        this.label = label;
        this.level = level;
    }
	
	public String getLabel() {
        return label;
    }
	
	public int getLevel() {
        return level;
    }
	
	 @Override
	 public String toString() {
		 return label;
	 }
	
	 public static Priority fromString(String label) {
	        for (Priority p : Priority.values()) {
	            if (p.label.equalsIgnoreCase(label)) {
	                return p;
	            }
	        }
	        return null;
	    }
}
