#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <utility>

class Rules {
public:
    Rules();
    ~Rules() = default;
    
    // Deleted copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    bool checkCollision(const Snake& snake, const Map& map) const;
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    void updateGameState(Snake& snake, Food& food, const Map& map);

private:
    static constexpr int score_per_food_ = 10;
};

#endif // RULES_H