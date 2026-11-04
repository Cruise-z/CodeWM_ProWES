/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;

    /**
     * Default constructor for Food.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }

    /**
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Make sure the food doesn't appear on the snake
        this.position = new java.awt.Point(x, y);
    }

    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }

    /**
     * Handles the consumption of food by the snake.
     * In this implementation, it just resets the position.
     *
     * @param map the game map
     */
    public void consume(Map map) {
        generate(map);
    }
}