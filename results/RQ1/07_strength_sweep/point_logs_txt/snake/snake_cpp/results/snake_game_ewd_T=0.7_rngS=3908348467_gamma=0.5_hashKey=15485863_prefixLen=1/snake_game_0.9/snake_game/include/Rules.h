#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    // Check if snake collides with boundaries or itself
    static bool checkCollision(const Snake& snake, const Map& map);
    
    // Check if snake has consumed food
    static bool checkFoodConsumption(const Snake& snake, const Food& food);
    
    // Update game state based on current conditions
    static void updateGameState(Snake& snake, Food& food, const Map& map);
};

#endif // RULES_H