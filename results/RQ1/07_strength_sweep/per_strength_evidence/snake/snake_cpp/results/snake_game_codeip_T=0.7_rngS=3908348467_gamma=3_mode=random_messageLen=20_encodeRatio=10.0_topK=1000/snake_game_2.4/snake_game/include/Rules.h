#ifndef RULES_H
#define RULES_H

#include <utility>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Manages the game rules and state transitions
 * 
 * This class encapsulates all the game logic including collision detection,
 * food consumption checks, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Check if the snake has collided with the boundaries or itself
     * 
     * @param head_position The current head position of the snake
     * @param map The game map to check against
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(const Position& head_position, const Map& map) const;

    /**
     * @brief Check if the snake has consumed the food
     * 
     * @param snake_head The head position of the snake
     * @param food_position The current position of the food
     * @return true if food was consumed, false otherwise
     */
    bool check_food_consumption(const Position& snake_head, const Position& food_position) const;

    /**
     * @brief Update the game state based on current conditions
     * 
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @param map Reference to the map object
     * @return true if game should continue, false if game over
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map) const;

private:
    /// @brief Threshold for determining when snake collides with itself (in pixels)
    static constexpr int COLLISION_THRESHOLD = 1;
};

#endif // RULES_H