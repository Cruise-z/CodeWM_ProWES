#ifndef RULES_H
#define RULES_H

#include <cstdint>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * Implements game rules and state transitions
 */
class Rules {
public:
    /**
     * Constructs rules with reference to game map
     * @param map Reference to the game map
     */
    explicit Rules(const Map& map);
    
    ~Rules() = default;
    
    /**
     * Checks if snake has collided with boundaries or itself
     * @param snake Reference to the snake object
     * @return True if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake) const;
    
    /**
     * Checks if snake has consumed food
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return True if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    /**
     * Updates game state based on current conditions
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @param score Reference to the score variable to update
     * @return True if game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, std::uint32_t& score);

private:
    const Map& map_;  // Reference to map for boundary checks
};

#endif // RULES_H