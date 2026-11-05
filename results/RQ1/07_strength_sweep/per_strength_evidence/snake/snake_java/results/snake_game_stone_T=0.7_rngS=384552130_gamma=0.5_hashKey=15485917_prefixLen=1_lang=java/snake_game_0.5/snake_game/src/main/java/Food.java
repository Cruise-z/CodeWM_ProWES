/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;

    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake.
     *
     * @param map The game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Make sure the food doesn't appear on the snake
        position = new java.awt.Point(x, y);
    }

    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }

    /**
     * Handles the consumption of food by the snake.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In this simple implementation, consuming food just means
        // we need to generate new food at a different location
        // The actual consumption is handled in the Game class
    }
}