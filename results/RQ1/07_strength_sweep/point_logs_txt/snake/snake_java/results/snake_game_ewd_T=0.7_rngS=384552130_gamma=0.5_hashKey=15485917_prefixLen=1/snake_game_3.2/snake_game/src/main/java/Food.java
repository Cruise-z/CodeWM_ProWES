/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    /** The current position of the food item */
    private java.awt.Point position;
    
    /** The random number generator for food placement */
    private java.util.Random random;

    /**
     * Constructor for the Food class.
     * Initializes the food with a random position.
     */
    public Food() {
        this.random = new java.util.Random();
        this.position = new java.awt.Point(0, 0);
    }

    /**
     * Generates a new food position on the game map.
     * The new position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // Keep generating new positions until we find one that doesn't collide with snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Check if this position collides with any part of the snake
            validPosition = !map.isSnakeColliding(x, y);
            
            // If valid, set the position
            if (validPosition) {
                position.setLocation(x, y);
            }
        }
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }

    /**
     * Handles the consumption of food by the snake.
     * This method is called when the snake successfully eats the food.
     * Note: The actual removal of food from the game is handled by the Game class.
     */
    public void consume() {
        // In this simple implementation, we don't need to do anything special
        // when consuming food, as the Game class handles the generation of new food
    }
}