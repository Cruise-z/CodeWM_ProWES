#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    Rules();
    ~Rules() = default;
    
    bool CheckCollision(const Snake& snake, const Food& food) const;
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;
    bool UpdateGameState(Snake& snake, Food& food, const Map& map) const;

private:
    // Helper method to check if snake collides with itself
    bool IsSnakeCollidingWithSelf(const Snake& snake) const;
    
    // Helper method to check if snake hits the boundary
    bool IsSnakeOutOfBounds(const Snake& snake, const Map& map) const;
};

#endif // RULES_H