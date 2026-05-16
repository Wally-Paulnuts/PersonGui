// Gavin Wicker
// OCCC Spring 2026
// Advanced Java
// Person

import java.io.Serializable;

public class Person implements Serializable, Comparable<Person> {
	private String firstName;
    private String lastName;
    private OCCCDate dob;

    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = new OCCCDate();
    }

    public Person(String firstName, String lastName, OCCCDate dob) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = new OCCCDate(dob);
    }

    public Person(Person p) {
        this.firstName = p.firstName;
        this.lastName = p.lastName;
        this.dob = new OCCCDate(p.dob);
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public OCCCDate getDOB() {
        return new OCCCDate(dob);
    }

    public int getAge() {
        return dob.getDifferenceInYears();
    }

    public String toString() {
        return lastName + ", " + firstName + " (" + dob.toString() + ")";
    }

    public boolean equals(Person p) {
        if (p == null) {
            return false;
        }

        return this.firstName.equalsIgnoreCase(p.firstName)
            && this.lastName.equalsIgnoreCase(p.lastName)
            && this.dob.equals(p.dob);
    }

    protected String getClassIdentity() {
        return firstName + " " + lastName;
    }

    public void eat() {
        System.out.println(getClassIdentity() + " is eating...");
    }

    public void sleep() {
        System.out.println(getClassIdentity() + " is sleeping...");
    }

    public void play() {
        System.out.println(getClassIdentity() + " is playing...");
    }

    public void run() {
        System.out.println(getClassIdentity() + " is running...");
    }
    
    @Override
    public int compareTo(Person next) {
    	int lastCompare = this.lastName.compareToIgnoreCase(next.lastName);
    	if (lastCompare !=0) {
    		return lastCompare;
    	}
    	
    	int firstCompare = this.firstName.compareToIgnoreCase(next.firstName);
    	if (firstCompare != 0) {
    		return firstCompare;
    	}
    	
    	return this.dob.compareTo(next.dob);
    }
}
