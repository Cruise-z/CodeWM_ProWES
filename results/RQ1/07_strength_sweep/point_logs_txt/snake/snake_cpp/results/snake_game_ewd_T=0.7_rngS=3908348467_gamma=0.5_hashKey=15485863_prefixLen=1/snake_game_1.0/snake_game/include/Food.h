#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include <random>

class Food {
private:
    Position position_;
    std::mt19937 rng_;  // Random number generator
    
public:
    Food();
    ~Food() = default;
    
    void Generate(const Map& map);
    Position GetPosition() const;
    bool IsConsumed() const;
};

#endif // FOOD_H