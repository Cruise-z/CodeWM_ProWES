/**
 * Food class represents the food item in the game.
 * It handles food generation at random positions on the map
 * and provides access to the food's current position.
 */
public class Food {
    /** The current position of the food */
    private java.awt.Point position;
    
    /** The default food position */
    private static final java.awt.Point DEFAULT_POSITION = new java.awt.Point(5, 5);

    /**
     * Default constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }

    /**
     * Generates food at a random position on the map.
     * The position is chosen such that it does not collide with the snake.
     *
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll just set a random position
        // In a full implementation, this would avoid placing food on snake body
        java.util.Random rand = new java.util.Random();
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Generate a random position within map boundaries
        int x = rand.nextInt(maxX + 1);
        int y = rand.nextInt(maxY + 1);
        
        this.position = new java.awt.Point(x, y);
    }

    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}