#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include "Snake.h"
#include <random>

struct Position;

class Food {
public:
    explicit Food(const Map& map);
    ~Food() = default;
    
    void generate(const Map& map);
    void consume();
    Position getPosition() const;
    bool isConsumed() const;
    
private:
    Position position_;
    bool consumed_;
    const Map& map_;
    std::mt19937 rng_;
    std::uniform_int_distribution<int> x_dist_;
    std::uniform_int_distribution<int> y_dist_;
};

#endif // FOOD_H