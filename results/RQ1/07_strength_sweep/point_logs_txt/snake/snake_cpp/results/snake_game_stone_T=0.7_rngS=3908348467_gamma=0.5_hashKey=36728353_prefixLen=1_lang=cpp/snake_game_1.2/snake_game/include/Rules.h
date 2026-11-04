#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <cstdint>

// Forward declaration of Game class to avoid circular dependency
class Game;

/**
 * Game rules and state transition logic
 */
class Rules {
public:
    Rules();
    ~Rules() = default;
    
    // Deleted copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    /**
     * Checks if the snake collides with the map boundaries
     * @param snake Reference to the snake object
     * @param map Reference to the game map
     * @return True if collision with boundary occurs, false otherwise
     */
    bool checkBoundaryCollision(const Snake& snake, const Map& map) const;
    
    /**
     * Checks if the snake collides with itself
     * @param snake Reference to the snake object
     * @return True if self-collision occurs, false otherwise
     */
    bool checkSelfCollision(const Snake& snake) const;
    
    /**
     * Checks if the snake has consumed food
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return True if snake head position matches food position, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    /**
     * Updates the game state based on current conditions
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @param map Reference to the game map
     * @param game Reference to the game object for state updates
     * @return True if game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map, Game& game) const;

private:
    static constexpr uint16_t INITIAL_SNAKE_LENGTH = 3;
};

#endif // RULES_H