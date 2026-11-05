#ifndef FOOD_H
#define FOOD_H

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position and provides methods for
 * generating new food at valid positions and consuming existing food.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object.
     * 
     * Initializes the food with a default invalid position.
     */
    Food();

    /**
     * @brief Generate food at a specified position.
     * 
     * Places the food at the given coordinates. The position should be
     * valid according to the game map boundaries.
     * 
     * @param x The x-coordinate where food should be generated.
     * @param y The y-coordinate where food should be generated.
     */
    void generate(int x, int y);

    /**
     * @brief Consume the current food.
     * 
     * Marks the current food as consumed. After calling this method,
     * the food position becomes invalid until generate() is called again.
     */
    void consume();

    /**
     * @brief Get the food's current x-position.
     * 
     * @return int The x-coordinate of the food, or -1 if food is not active.
     */
    int getX() const;

    /**
     * @brief Get the food's current y-position.
     * 
     * @return int The y-coordinate of the food, or -1 if food is not active.
     */
    int getY() const;

    /**
     * @brief Check if food is currently active (has a valid position).
     * 
     * @return true if food is active and has a valid position.
     * @return false if food has been consumed or not yet generated.
     */
    bool isActive() const;

private:
    int x_;         ///< X coordinate of the food, or -1 if inactive
    int y_;         ///< Y coordinate of the food, or -1 if inactive
};

#endif // FOOD_H