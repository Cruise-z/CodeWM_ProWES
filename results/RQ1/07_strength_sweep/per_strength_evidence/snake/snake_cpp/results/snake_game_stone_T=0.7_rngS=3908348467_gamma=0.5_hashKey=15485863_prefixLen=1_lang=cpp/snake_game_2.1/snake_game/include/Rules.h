#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    Rules();
    ~Rules() = default;
    
    // Collision detection methods
    bool CheckCollision(const Snake& snake, const Food& food) const;
    bool CheckSelfCollision(const Snake& snake) const;
    bool CheckWallCollision(const Snake& snake, const Map& map) const;
    
    // Food consumption methods
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;
    
    // Game state update methods
    void UpdateGameState(Snake& snake, Food& food, Map& map) const;
    
    // Utility methods
    bool IsGameOver(const Snake& snake, const Map& map) const;
};

#endif // RULES_H