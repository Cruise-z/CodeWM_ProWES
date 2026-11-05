#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <utility>

/**
 * @brief Food entity class
 * 
 * This class represents the food in the game, handling its generation,
 * consumption, and position tracking.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     */
    Food();

    /**
     * @brief Generate new food at a random position
     * 
     * This method places food at a random position on the game map
     * that does not overlap with the snake's body.
     * 
     * @param snake Reference to the snake object to avoid overlapping
     * @param map_width Width of the game map
     * @param map_height Height of the game map
     */
    void generate(const Snake& snake, int map_width, int map_height);

    /**
     * @brief Consume the food
     * 
     * This method marks the food as consumed and prepares it for
     * regeneration.
     */
    void consume();

    /**
     * @brief Get the current position of the food
     * @return Position of the food
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Check if food is currently consumed
     * @return True if food is consumed, false otherwise
     */
    bool isConsumed() const;

    /**
     * @brief Set the position of the food
     * @param pos New position for the food
     */
    void setPosition(const std::pair<int, int>& pos);

private:
    std::pair<int, int> position_;  ///< Current position of the food
    bool consumed_;                 ///< Flag indicating if food is consumed
};

#endif // FOOD_H