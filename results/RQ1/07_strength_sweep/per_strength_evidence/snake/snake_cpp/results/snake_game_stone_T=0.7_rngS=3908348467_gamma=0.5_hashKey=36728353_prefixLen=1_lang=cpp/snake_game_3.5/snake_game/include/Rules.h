#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    Rules();
    ~Rules() = default;
    
    // Deleted copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    /**
     * Checks if the snake collides with the boundaries of the map
     * @param snake The snake to check
     * @param map The game map
     * @return True if collision with boundaries, false otherwise
     */
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;
    
    /**
     * Checks if the snake collides with itself
     * @param snake The snake to check
     * @return True if self-collision detected, false otherwise
     */
    bool checkSelfCollision(const Snake& snake) const;
    
    /**
     * Checks if the snake has consumed the food
     * @param snake The snake
     * @param food The food
     * @return True if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    /**
     * Updates the game state based on current conditions
     * @param snake The snake
     * @param food The food
     * @param map The game map
     * @return True if game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map) const;

private:
    // No private members needed for this implementation
};

#endif // RULES_H