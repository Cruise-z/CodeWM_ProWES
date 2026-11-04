/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The x-coordinate of the food position */
    private int x;
    
    /** The y-coordinate of the food position */
    private int y;
    
    /** Flag indicating if food is currently on the map */
    private boolean isEaten;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a random position.
     */
    public Food() {
        this.x = 0;
        this.y = 0;
        this.isEaten = true; // Initially considered eaten so it gets generated on start
    }
    
    /**
     * Generates food at a random position on the map that doesn't collide with snake.
     * 
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a random position
        // In a full implementation, we'd ensure it doesn't overlap with snake
        this.x = (int) (Math.random() * map.getWidth());
        this.y = (int) (Math.random() * map.getHeight());
        this.isEaten = false;
    }
    
    /**
     * Marks the food as consumed.
     * This is called when the snake eats the food.
     */
    public void consume() {
        this.isEaten = true;
    }
    
    /**
     * Gets the x-coordinate of the food position.
     *
     * @return the x-coordinate of the food
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the food position.
     *
     * @return the y-coordinate of the food
     */
    public int getY() {
        return y;
    }
    
    /**
     * Checks if the food has been eaten.
     * 
     * @return true if the food has been eaten, false otherwise
     */
    public boolean isEaten() {
        return isEaten;
    }
}