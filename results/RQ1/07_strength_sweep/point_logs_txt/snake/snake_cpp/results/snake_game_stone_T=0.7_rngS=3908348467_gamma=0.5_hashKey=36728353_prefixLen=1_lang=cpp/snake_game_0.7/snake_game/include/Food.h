#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include "Snake.h"
#include <random>

struct Position;

class Food {
public:
    Food();
    ~Food() = default;
    
    Position Generate(const Map& map);
    bool IsAtPosition(const Position& pos) const;
    void Consume();

private:
    Position position_;
    std::mt19937 rng_;
    std::uniform_int_distribution<int> x_dist_;
    std::uniform_int_distribution<int> y_dist_;
    bool is_consumed_;
};

#endif // FOOD_H