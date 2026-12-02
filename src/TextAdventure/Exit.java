package TextAdventure;

/**
 *
 * @author yigitozbek
 */
public class Exit {

    private String name;
    private String description;
    private String transition;
    private Room destination;
    private Item requiredItem;
    private boolean creatureBlocks;

    public Exit(String name, String description, String transition) {
        this.name = name;
        this.description = description;
        this.transition = transition;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getTransition() {
        return transition;
    }

    public Room getDestination() {
        return destination;
    }

    public Item getRequiredItem() {
        return requiredItem;
    }

    public boolean getCreatureBlocks() {
        return creatureBlocks;
    }

    public void setDestination(Room destination) {
        this.destination = destination;
    }

    public void setRequiredItem(Item item) {
        requiredItem = item;
    }

    public void setCreatureBlocks(boolean value) {
        creatureBlocks = value;
    }

}
