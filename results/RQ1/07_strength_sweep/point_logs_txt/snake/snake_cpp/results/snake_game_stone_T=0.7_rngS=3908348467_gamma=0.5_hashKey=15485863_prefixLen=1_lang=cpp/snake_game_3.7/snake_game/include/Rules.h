#ifndef RULES_H
#define RULES_H

#include <cstdint>
#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules() = default;
    
    // Deleted copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    // Check if snake collides with walls or itself
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if snake has consumed food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Flag to track if game is over
    bool game_over_;
};

#endif // RULES_H