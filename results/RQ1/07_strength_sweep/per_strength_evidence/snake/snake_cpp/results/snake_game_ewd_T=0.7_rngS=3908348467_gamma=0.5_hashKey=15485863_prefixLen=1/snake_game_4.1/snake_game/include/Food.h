#ifndef FOOD_H
#define FOOD_H

#include <utility>

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class handles the food's position and generation logic.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Generates food at a random position within the given bounds.
     * 
     * @param width The width of the game map
     * @param height The height of the game map
     */
    void generate(int width, int height);

    /**
     * @brief Consumes the food, removing it from the game.
     * 
     * This method is called when the snake eats the food.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return The current food position as a pair of integers (x, y)
     */
    const std::pair<int, int>& getPosition() const;

    /**
     * @brief Sets the position of the food.
     * 
     * @param position The new food position as a pair of integers (x, y)
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Checks if the food is currently present in the game.
     * 
     * @return true if the food exists, false otherwise
     */
    bool isPresent() const;

private:
    std::pair<int, int> position_;  ///< Current position of the food
    bool present_;                  ///< Flag indicating if food is currently present
};

#endif // FOOD_H