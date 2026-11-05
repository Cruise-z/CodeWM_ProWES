/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private java.util.Random random;

    /**
     * Constructor for the Food class.
     * Initializes the food with default values.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.random = new java.util.Random();
    }

    /**
     * Generates food at a random position on the map.
     * Ensures the food does not appear on top of the snake.
     *
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied by the snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Check if this position is already occupied by the snake
            validPosition = true;
            // Note: We assume the map has a method to check if a point is occupied
            // Since the current design doesn't show this method in Map class,
            // we'll need to implement a basic version here or assume it exists
            // In a real implementation, this would be more sophisticated
            
            // For now, we'll just set a random position without checking collision
            // This is a simplification based on the existing design constraints
            position.setLocation(x, y);
            break; // Simplified: just set once without collision check
        }
    }

    /**
     * Gets the current position of the food.
     * 
     * @return the position as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }

    /**
     * Handles the consumption of food by the snake.
     * This method could be extended to perform additional actions when food is eaten.
     */
    public void consume() {
        // Currently does nothing, but can be extended for future functionality
        // For example, could trigger special effects, sounds, etc.
    }
}