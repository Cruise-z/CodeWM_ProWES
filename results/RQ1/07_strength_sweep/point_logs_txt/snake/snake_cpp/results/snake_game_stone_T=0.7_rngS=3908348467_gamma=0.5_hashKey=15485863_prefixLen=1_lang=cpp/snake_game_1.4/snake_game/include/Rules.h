#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    Rules();
    ~Rules() = default;

    // Delete copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;

    bool CheckCollision(const Snake& snake, const Map& map) const;
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;
    void UpdateGameState(Snake& snake, Food& food, const Map& map);

private:
    static constexpr int kDefaultScoreIncrement = 10;
};

#endif // RULES_H