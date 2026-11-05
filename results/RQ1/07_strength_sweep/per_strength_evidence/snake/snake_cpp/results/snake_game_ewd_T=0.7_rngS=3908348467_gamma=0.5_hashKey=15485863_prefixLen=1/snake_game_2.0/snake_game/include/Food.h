#ifndef FOOD_H
#define FOOD_H

#include <cstdint>
#include "Snake.h"  // Include Snake to use Position type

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
     * ensuring it doesn't overlap with the snake's body.
     * 
     * @param map_width Width of the game map
     * @param map_height Height of the game map
     * @param snake Current snake object to avoid overlapping positions
     */
    void generate(std::uint32_t map_width, std::uint32_t map_height, const Snake& snake);

    /**
     * @brief Consume the food
     * 
     * Marks the food as consumed. In a real implementation this might
     * trigger regeneration or other side effects.
     */
    void consume();

    /**
     * @brief Get the current position of the food
     * 
     * @return Position of the food
     */
    Position getPosition() const;

    /**
     * @brief Check if food is currently available
     * 
     * @return true if food exists, false otherwise
     */
    bool isAvailable() const;

    /**
     * @brief Set the position of the food
     * 
     * @param position New food position
     */
    void setPosition(const Position& position);

private:
    /// Position of the food
    Position position_;
    
    /// Flag indicating whether food is currently available
    bool available_;
};

#endif // FOOD_H