#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    Rules();
    ~Rules();
    
    bool checkCollision(const Snake& snake, const Map& map) const;
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    // No private members needed for this implementation
};

#endif // RULES_H