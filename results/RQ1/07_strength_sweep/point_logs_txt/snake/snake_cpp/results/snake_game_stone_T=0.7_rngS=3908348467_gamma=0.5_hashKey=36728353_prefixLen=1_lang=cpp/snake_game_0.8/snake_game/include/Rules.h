#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Contains game rules and state transition logic
 * 
 * This class encapsulates all the business logic for the snake game,
 * including collision detection, food consumption checks, and game state updates.
 */
class Rules {
public:
    /**
     * @brief Construct a new Rules object
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();
    
    /**
     * @brief Destroy the Rules object
     */
    ~Rules() = default;
    
    /**
     * @brief Check if the snake has collided with boundaries or itself
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check against
     * @return true if collision detected, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    /**
     * @brief Check if the snake has consumed food
     * 
     * @param snake The snake to check
     * @param food The food to check against
     * @return true if food is consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    /**
     * @brief Update the game state based on current conditions
     * 
     * This method handles game state transitions such as:
     * - Updating score
     * - Checking win/lose conditions
     * - Managing game over states
     * 
     * @param snake The snake in the game
     * @param food The food in the game
     * @param map The game map
     * @return true if game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);
};

#endif // RULES_H