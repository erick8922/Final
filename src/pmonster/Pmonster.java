
package pmonster;

import java.io.Serializable;

public class Pmonster implements Serializable{
    
    private int id;
    private String name;
    private String type;
    private int level;
    private double weight;
    private String ability;
 
    public Pmonster(int id, String name, String type, int level, double weight, String ability) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.level = level;
        this.weight = weight;
        this.ability = ability;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getAbility() {
        return ability;
    }

    public void setAbility(String ability) {
        this.ability = ability;
    }
    
    
}
