#ifndef FOOD_H
#define FOOD_H

/**
 * @brief Represents the food entity in the game
 * 
 * This class manages the food's position and generation mechanics.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     * 
     * Initializes the food at position (0, 0)
     */
    Food();

    /**
     * @brief Destroy the Food object
     */
    ~Food();

    /**
     * @brief Generate food at specified position
     * 
     * @param x the x coordinate to place the food
     * @param y the y coordinate to place the food
     */
    void generate(int x, int y);

    /**
     * @brief Consume the food (e.g., when snake eats it)
     * 
     * This method marks the food as consumed and resets its position.
     */
    void consume();

    /**
     * @brief Get the current x position of the food
     * 
     * @return int the x coordinate
     */
    int getX() const;

    /**
     * @brief Get the current y position of the food
     * 
     * @return int the y coordinate
     */
    int getY() const;

    /**
     * @brief Check if food is currently active/visible
     * 
     * @return true if food is active
     * @return false if food has been consumed
     */
    bool isActive() const;

private:
    // Food position
    int x_;
    int y_;
    
    // Food state
    bool active_;
};

#endif // FOOD_H