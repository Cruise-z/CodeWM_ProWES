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
    bool CheckFoodConsumption(const Snake& snake, const Position& food_position) const;
    void UpdateGameState(Snake& snake, Food& food, const Map& map);

private:
    static constexpr int kScorePerFood = 10;
};

#endif // RULES_H