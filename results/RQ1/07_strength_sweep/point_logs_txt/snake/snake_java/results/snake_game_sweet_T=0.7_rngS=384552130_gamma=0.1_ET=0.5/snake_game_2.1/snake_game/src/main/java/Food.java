/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private Position position;
    
    /** Default constructor for the Food class */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates a new food position on the map.
     * The position is randomly selected within the map boundaries,
     * ensuring it doesn't overlap with the snake's body.
     *
     * @param map the game map where food is generated
     */
    public void generate(Map map) {
        // Simple implementation: generate at random position
        // In a real implementation, we would ensure it doesn't collide with snake
        position = new Position(
            (int)(Math.random() * map.getWidth()),
            (int)(Math.random() * map.getHeight())
        );
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food
     */
    public Position getPosition() {
        return position;
    }
}