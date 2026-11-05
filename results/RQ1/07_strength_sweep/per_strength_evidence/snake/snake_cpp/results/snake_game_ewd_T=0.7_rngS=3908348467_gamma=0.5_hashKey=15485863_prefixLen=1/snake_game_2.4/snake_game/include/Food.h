#ifndef FOOD_H
#define FOOD_H

#include <cstdint>
#include "Snake.h"  // Include Snake to use Position struct

/**
 * @brief Food entity class
 * 
 * This class represents the food in the game, handling its generation
 * and consumption by the snake.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     * 
     * Initializes the food at a default position.
     */
    Food();

    /**
     * @brief Generate new food at a random position
     * 
     * Places the food at a random valid position on the game map,
     * ensuring it doesn't overlap with the snake's current position.
     * 
     * @param snake The snake object to avoid overlapping with
     * @param map_width Width of the game map
     * @param map_height Height of the game map
     */
    void generate(const Snake& snake, std::int32_t map_width, std::int32_t map_height);

    /**
     * @brief Consume the food
     * 
     * Marks the food as consumed and prepares it for respawning.
     * 
     * @return true if food was successfully consumed
     * @return false if food was already consumed
     */
    bool consume();

    /**
     * @brief Get the current position of the food
     * 
     * @return Position of the food
     */
    const Position& getPosition() const;

    /**
     * @brief Check if the food is currently consumed
     * 
     * @return true if food is consumed
     * @return false if food is available
     */
    bool isConsumed() const;

    /**
     * @brief Set the position of the food
     * 
     * @param pos New food position
     */
    void setPosition(const Position& pos);

private:
    /// Current position of the food
    Position position_;
    
    /// Flag indicating whether the food is currently consumed
    bool consumed_;
};

#endif // FOOD_H