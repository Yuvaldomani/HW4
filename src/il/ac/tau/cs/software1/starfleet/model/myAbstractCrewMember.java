package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember {

    protected String name;
    protected int age;
    protected int yearsInService; 
    
    public myAbstractCrewMember(int age, int yearsInService, String name){
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }
	// The name of the crew member. It is unique: no two crew members have the same name
    @Override
	public String getName(){
        return this.name;
    }

	// The age of the crew member, in Earth years
    @Override
	public int getAge(){
        return this.age;
    }

	// The number of years that the crew member has served in the fleet, in Earth years
    @Override
	public int getYearsInService(){
        return this.yearsInService;
    }   

    @Override
    public boolean equals(Object obj){
        if(obj instanceof CrewMember){
            CrewMember member = (CrewMember)obj; 
            return Objects.equals(this.name,member.getName());
        }
        return false;
    }
    
    @Override
    public int hashCode(){
        return Objects.hashCode(this.name);
    }
}
