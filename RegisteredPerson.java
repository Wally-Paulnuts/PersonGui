// Gavin Wicker
// OCCC Spring 2026
// Advanced Java
// Registered Person

public class RegisteredPerson extends Person {
	private String govID;

	public RegisteredPerson(String firstName, String lastName, String govID) {
	    super(firstName, lastName);
	    this.govID = govID;
	}
	
    public RegisteredPerson(String firstName, String lastName, OCCCDate dob, String govID) {
        super(firstName, lastName, dob);
        this.govID = govID;
    }

    public RegisteredPerson(Person p, String govID) {
        super(p);
        this.govID = govID;
    }

    public RegisteredPerson(RegisteredPerson p) {
        super(p);
        this.govID = p.govID;
    }

    public String getGovernmentID() {
        return govID;
    }

    public boolean equals(RegisteredPerson p) {
        if (p == null) {
            return false;
        }

        return super.equals(p) && this.govID.equals(p.govID);
    }

    public boolean equals(Person p) {
        return super.equals(p);
    }

    public String toString() {
        return super.toString() + " [" + govID + "]";
    }
    
    @Override
    public int compareTo(Person next) {
    	int personCompare = super.compareTo(next);
    	if (personCompare !=0) {
    		return personCompare;
    	}
    	
    	if (next instanceof RegisteredPerson) {
    		RegisteredPerson rp = (RegisteredPerson) next;
    		return this.govID.compareTo(rp.govID);
    	}
    	
    	return personCompare;
    }
}
