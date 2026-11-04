#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    Rules();
    ~Rules() = default;
    
    // Check if snake collides with walls or itself
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    // Check if snake has consumed food
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Update game state based on current conditions
    void updateGameState(Snake& snake, Food& food, const Map& map);
};

#endif // RULES_H