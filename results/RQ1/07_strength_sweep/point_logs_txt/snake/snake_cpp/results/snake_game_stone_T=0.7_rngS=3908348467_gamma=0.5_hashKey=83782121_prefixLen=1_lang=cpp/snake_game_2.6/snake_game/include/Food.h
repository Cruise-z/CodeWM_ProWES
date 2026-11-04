#ifndef FOOD_H
#define FOOD_H

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position and provides methods
 * to generate new food at random locations and consume existing food.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default position at (0, 0).
     */
    Food();

    /**
     * @brief Generates new food at a random position.
     * 
     * @param max_x The maximum x coordinate for food placement.
     * @param max_y The maximum y coordinate for food placement.
     */
    void generate(int max_x, int max_y);

    /**
     * @brief Consumes the food, typically called when the snake eats it.
     * 
     * This method resets the food to an invalid position after consumption.
     */
    void consume();

    /**
     * @brief Gets the current x position of the food.
     * 
     * @return The x coordinate of the food.
     */
    int getX() const;

    /**
     * @brief Gets the current y position of the food.
     * 
     * @return The y coordinate of the food.
     */
    int getY() const;

    /**
     * @brief Sets the position of the food.
     * 
     * @param x The new x coordinate.
     * @param y The new y coordinate.
     */
    void setPosition(int x, int y);

    /**
     * @brief Checks if the food is currently active (i.e., not consumed).
     * 
     * @return true if the food is active, false otherwise.
     */
    bool isActive() const;

private:
    int x_;           ///< The x coordinate of the food
    int y_;           ///< The y coordinate of the food
    bool active_;     ///< Flag indicating if the food is currently active
};

#endif // FOOD_H