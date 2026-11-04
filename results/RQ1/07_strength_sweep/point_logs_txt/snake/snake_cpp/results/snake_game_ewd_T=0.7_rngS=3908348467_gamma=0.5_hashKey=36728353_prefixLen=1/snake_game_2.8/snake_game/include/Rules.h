#ifndef RULES_H
#define RULES_H

#include <cstdint>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * Implements game rules and state transitions for the Snake game
 */
class Rules {
public:
    /**
     * Constructs rules with a reference to the game map
     * @param map Reference to the game map
     */
    explicit Rules(const Map& map);
    
    /**
     * Default destructor
     */
    ~Rules() = default;
    
    /**
     * Checks if the snake has collided with the boundaries or itself
     * @param snake Reference to the snake object
     * @return True if collision occurred, false otherwise
     */
    bool checkCollision(const Snake& snake) const;
    
    /**
     * Checks if the snake has consumed food
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @return True if food was consumed, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    /**
     * Updates the game state based on current conditions
     * @param snake Reference to the snake object
     * @param food Reference to the food object
     * @param score Reference to the score variable to update
     * @param game_over Reference to the game over flag to update
     */
    void updateGameState(Snake& snake, Food& food, std::uint32_t& score, bool& game_over) const;

private:
    const Map& map_;  // Reference to map for boundary checks
};

#endif // RULES_H