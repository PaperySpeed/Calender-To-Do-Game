/**
 * <p>
 * This is the Monster sub class for creating Monster objects.
 * @version 5.0
 * </p>
 */
public class Monster extends Person{
    private double damage;
    /**
     * <p>
     * Default constructor for Monster class.
     * </p>
     */
    public Monster(){
        this.name = "";
        this.damage = 0;
    }
    /**
     * <p>
     * Default constructor for Monster class with parameters.
     * @param name The name of the monster.
     * @param damage The damage that the monster can do.
     * </p>
     */
    public Monster(String name, double damage){
        this.name = name;
        this.damage = damage;
    }
    /**
     * <p>
     * Gets the name of the Monster object.
     * @return name The name of the monster.
     * </p>
     */
    public String getName(){
        return name;
    }
    /**
     * <p>
     * Sets the name for the Monster object.
     * @param name The name of the monster.
     * </p>
     */
    public void setName(String name){
        this.name = name;
    }
    /**
     * <p>
     * Gets the damage of the Monster object.
     * @return damage The damage that the monster can do.
     * </p>
     */
    public double getDamage(){
        return damage;
    }
    /**
     * <p>
     * Sets the damage of the monster object.
     * @param damage The damage the monster can do.
     * </p>
     */
    public void setDamage(double damage){
        this.damage = damage;
    }
    /**
     * <p>
     * Converts the Monster object into a string.
     * @returns the name and damage of the Monster object.
     * </p>
     */
    @Override
    public String toString(){
        return name + "\n" + damage;
    }
}