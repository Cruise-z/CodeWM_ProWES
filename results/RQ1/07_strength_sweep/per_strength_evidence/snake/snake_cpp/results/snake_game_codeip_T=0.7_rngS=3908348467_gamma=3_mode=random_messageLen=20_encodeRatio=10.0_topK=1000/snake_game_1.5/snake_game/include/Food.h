#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"  // Include Snake to access Position struct

// Forward declaration to avoid circular dependencies
struct Position;

class Food {
public:
    explicit Food();
    ~Food() = default;
    
    // Generate food at a random position within map boundaries
    void generate(int mapWidth, int mapHeight);
    
    // Consume the food (e.g., when snake eats it)
    void consume();
    
    // Get current position of the food
    Position getPosition() const;
    
    // Check if food is currently active (not consumed)
    bool isActive() const;

private:
    Position position_;  // Current position of the food
    bool active_;        // Whether food is currently active/on the map
};

#endif // FOOD_H