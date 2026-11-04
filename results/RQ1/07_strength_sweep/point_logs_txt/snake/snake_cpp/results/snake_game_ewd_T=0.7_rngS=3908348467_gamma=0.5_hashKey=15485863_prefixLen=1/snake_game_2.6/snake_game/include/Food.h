#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position and provides methods for 
 * generating new food positions and consuming food.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at a default position.
     */
    Food();

    /**
     * @brief Generates a new random position for the food.
     * 
     * This method sets a new position for the food within the game map boundaries.
     * The exact implementation of randomness depends on the game's requirements.
     * 
     * @param max_x Maximum x-coordinate boundary
     * @param max_y Maximum y-coordinate boundary
     */
    void generate(int max_x, int max_y);

    /**
     * @brief Consumes the food by resetting its position.
     * 
     * This method is called when the snake eats the food. It resets the food's 
     * position to a new random location.
     * 
     * @param max_x Maximum x-coordinate boundary
     * @param max_y Maximum y-coordinate boundary
     */
    void consume(int max_x, int max_y);

    /**
     * @brief Gets the current position of the food.
     * 
     * @return A pair representing (x, y) coordinates of the food
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Sets the position of the food.
     * 
     * @param x The x-coordinate of the new food position
     * @param y The y-coordinate of the new food position
     */
    void setPosition(int x, int y);

private:
    std::pair<int, int> position_; ///< Current position of the food
};

#endif // FOOD_H