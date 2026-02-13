/**
 * <p>
 * This is the Person Super class to support sub classes such as Player and Monster.
 * @version 5.0
 * </p>
 */
public class Person{
    protected String name;
    /**
     * <p>
     * Default constructor for Person.
     * </p>
     */
    public Person(){
        this.name = "";
    }
    /**
     * <p>
     * Default constructor for Person with a parameter.
     * @param name The name of the person.
     * </p>
     */
    public Person(String name){
        this.name = name;
    }
    /**
     * <p>
     * Gets the name of the person.
     * @return name The name of the person.
     * </p>
     */
    public String getName(){
        return name;
    }
    /**
     * <p>
     * Sets the name of the person.
     * @param name The name of the person.
     * </p>
     */
    public void setName(String name){
        this.name = name;
    }
    /**
     * <p>
     * Converts the Person object to a string.
     * @return The Person object's name.
     */
    public String toString(){
        return "Name: " + name;
    }
}