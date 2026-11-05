#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    Rules();
    ~Rules() = default;
    
    bool checkCollision(const Snake& snake, const Map& map) const;
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Helper method to check if snake's head collides with its own body
    bool checkSelfCollision(const Snake& snake) const;
};

#endif // RULES_H