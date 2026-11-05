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
    bool updateGameState(Snake& snake, Food& food, const Map& map);

private:
    bool isGameOver(const Snake& snake, const Map& map) const;
};

#endif // RULES_H