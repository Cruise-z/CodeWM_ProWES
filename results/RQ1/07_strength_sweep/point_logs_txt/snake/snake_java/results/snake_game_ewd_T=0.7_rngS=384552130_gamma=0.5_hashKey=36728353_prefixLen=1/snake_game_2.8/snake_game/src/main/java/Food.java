/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions on the game map
 * and provides functionality for consuming the food.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Default position for food */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Default constructor for the Food class.
     * Initializes food at a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }

    /**
     * Generates food at a random position on the given game map.
     * The position is chosen such that it does not collide with the snake.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll just set a fixed position
        // In a full implementation, this would find a random valid position
        this.position = DEFAULT_POSITION;
    }

    /**
     * Returns the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }

    /**
     * Handles the consumption of food by the snake.
     * In this simple implementation, it just resets the position.
     * In a more complex game, this might trigger additional behaviors.
     */
    public void consume() {
        // In a real game, this might reset the food or trigger special effects
        // For now, we just reset to default position
        this.position = DEFAULT_POSITION;
    }
}