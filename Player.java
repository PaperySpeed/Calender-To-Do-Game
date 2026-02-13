/**
 * <p>
 * This is the Player sub class for creating Player objects.
 * @version 5.0
 * </p>
 */
public class Player extends Person{
    private double health;
    /**
     * <p>
     * Default constructor for a Player object.
     * </p>
     */
    public Player(){
        this.name = "";
        this.health = 0;
    }
    /**
     * <p>
     * Default constructor for a player object with parameters.
     * @param name The name of the player.
     * @param health The HP the player has.
     * </p>
     */
    public Player(String name, double health){
        this.name = name;
        this.health = health;
    }
    /**
     * <p>
     * Gets the name of the player object.
     * @return name The name of the player.
     * </p>
     */
    public String getName(){
        return name;
    }
    /**
     * <p>
     * Sets the name of the player object.
     * @param name The name of the player.
     * </p>
     */
    public void setName(String name){
        this.name = name;
    }
    /**
     * <p>
     * Gets the HP of the player object.
     * @return health The health of the player.
     * </p>
     */
    public double getHealth(){
        return health;
    }
    /**
     * <p>
     * Sets the HP of the player object.
     * @param health The HP of the player.
     * </p>
     */
    public void setHealth(double health){
        this.health = health;
    }
    /**
     * <p>
     * Returns the Player object as a string.
     * @return The name and HP of the Player object.
     * </p>
     */
    @Override
    public String toString(){
        return name + "\n" + health;
    }
}