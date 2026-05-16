// Gavin Wicker
// OCCC Spring 2026
// Advanced Java
// OCCC Person

public class OCCCPerson extends RegisteredPerson {
	private String studentID;
	
	public OCCCPerson(RegisteredPerson p, String studentID) {
		super(p);
		this.studentID = studentID;
	}
	
	public OCCCPerson(OCCCPerson p) {
		super(p);
		this.studentID = p.studentID;
	}
	
	public String getStudentID() {
		return studentID;
	}
	
	public OCCCPerson(String firstName, String lastName, OCCCDate dob, String govID, String studentID) {
		super (firstName, lastName, dob, govID);
		this.studentID = studentID;
	}
	
	public boolean equals(OCCCPerson p) {
		if (p == null) {
			return false;
		}
		
		return super.equals(p) && this.studentID.equals(p.studentID);
	}
	
	public boolean equals(RegisteredPerson p) {
		return super.equals(p);
	}
	
	public boolean equals(Person p) {
		return super.equals(p);
	}
	
	public String toString() {
		return super.toString() + " {" + studentID + "}";
	}
}
