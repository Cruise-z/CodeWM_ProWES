#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    Rules();
    ~Rules() = default;

    bool CheckCollision(const Snake& snake, const Map& map) const;
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;
    void UpdateGameState(Snake& snake, Food& food, Map& map);

private:
    // No private members needed for this implementation
};

#endif // RULES_H