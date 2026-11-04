#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <utility>

class Food {
private:
    std::pair<int, int> position;

public:
    Food();
    ~Food() = default;
    
    // Generate new food at random position
    void generate(const Snake& snake, int mapWidth, int mapHeight);
    
    // Consume food (returns true if food was consumed)
    bool consume(const Snake& snake);
    
    // Get current food position
    std::pair<int, int> getPosition() const;
    
    // Check if food exists at given position
    bool isAtPosition(int x, int y) const;
};

#endif // FOOD_H