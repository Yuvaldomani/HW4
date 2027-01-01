package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {
    
    protected String name;
    protected int commissionYear;
    protected float maximalSpeed;
    protected static final int FIRE_POWER = 10;
    protected Set<? extends CrewMember> crewMembers;

    public myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers){
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    // The name of the ship. It is unique: no two ships have the same name
	@Override
    public String getName(){
        return this.name;
    }

	// The year in which the ship was commissioned, in Earth years (for example, 2371)
    @Override
    public int getCommissionYear(){
        return this.commissionYear;
    }

	// The maximal speed of the ship, between 0 and 10
	@Override
    public float getMaximalSpeed(){
        return this.maximalSpeed;
    }

	// The fire power of the ship: every ship has a built-in fire power of 10,
	// and a battleship also has the fire power of the weapons that are installed on it
	@Override
    public int getFirePower(){
        return FIRE_POWER;
    }

	// The crew members of the ship
	@Override
    public Set<? extends CrewMember> getCrewMembers(){
        return this.crewMembers;
    }

	// The total cost of maintaining the ship for a year.
	// It is computed in a different way for every kind of ship.
	@Override
    public abstract int getAnnualMaintenanceCost();

    @Override
    public boolean equals(Object obj){
        if(obj instanceof Spaceship){
            Spaceship spaceship = (Spaceship)obj; 
            return Objects.equals(this.name,spaceship.getName());
        }
        return false;
    }
    
    @Override
    public int hashCode(){
        return Objects.hashCode(this.name);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + 
        "\n\tName=" + this.getName() + 
        "\n\tCommissionYear=" + this.getCommissionYear() + 
        "\n\tMaximalSpeed=" + this.getMaximalSpeed() + 
        "\n\tFirePower=" + this.getFirePower() + 
        "\n\tCrewMembers=" + this.getCrewMembers().size() + 
        "\n\tAnnualMaintenanceCost=" + this.getAnnualMaintenanceCost();    
    }

}
