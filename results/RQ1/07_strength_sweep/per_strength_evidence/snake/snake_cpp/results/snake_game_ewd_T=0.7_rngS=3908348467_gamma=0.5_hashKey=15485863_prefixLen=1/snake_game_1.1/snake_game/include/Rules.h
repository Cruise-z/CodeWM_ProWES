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
    bool UpdateGameState(Snake& snake, Food& food, const Map& map);

private:
    bool IsOutOfBounds(const Position& position, const Map& map) const;
    bool IsSelfCollision(const Snake& snake) const;
};

#endif // RULES_H