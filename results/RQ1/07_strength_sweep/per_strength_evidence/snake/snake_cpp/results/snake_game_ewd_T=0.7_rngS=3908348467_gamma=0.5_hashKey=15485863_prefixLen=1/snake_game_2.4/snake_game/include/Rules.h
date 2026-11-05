#ifndef RULES_H
#define RULES_H

#include <cstdint>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Game rules and state transition manager
 * 
 * This class encapsulates all the game rules including collision detection,
 * food consumption logic, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     */
    Rules();

    /**
     * @brief Check for collisions between snake and map boundaries or itself
     * 
     * Determines if the snake has collided with the game map boundaries
     * or with its own body segments.
     * 
     * @param snake The snake object to check
     * @param map The game map to check against
     * @return true if collision occurred
     * @return false if no collision
     */
    bool checkCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Check if snake has consumed food
     * 
     * Determines if the snake's head is at the same position as the food.
     * 
     * @param snake The snake object to check
     * @param food The food object to check against
     * @return true if food was consumed
     * @return false if no consumption occurred
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Update game state based on current conditions
     * 
     * Handles the complete game state update cycle including:
     * - Checking for collisions
     * - Checking for food consumption
     * - Updating snake position
     * - Updating food status
     * 
     * @param snake The snake object to update
     * @param food The food object to update
     * @param map The game map to check against
     */
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    /// Flag to track if game is over
    bool game_over_;
};

#endif // RULES_H