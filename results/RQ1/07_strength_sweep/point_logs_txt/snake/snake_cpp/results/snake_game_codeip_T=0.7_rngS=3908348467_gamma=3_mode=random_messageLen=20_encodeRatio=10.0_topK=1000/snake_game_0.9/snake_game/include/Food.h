#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <utility>

// Forward declaration to avoid circular dependencies
struct Position {
    int x;
    int y;
    
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Food {
private:
    Position position_;

public:
    Food();
    ~Food() = default;
    
    // Generate food at a random position
    void generate();
    
    // Generate food at specific position
    void generate(const Position& position);
    
    // Consume the food (reset its position)
    void consume();
    
    // Get current food position
    Position getPosition() const;
    
    // Check if food is at given position
    bool isAtPosition(const Position& position) const;
};

#endif // FOOD_H