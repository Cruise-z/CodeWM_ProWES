#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include <cstdlib>
#include <ctime>

// Forward declaration to avoid circular dependency
struct Position;

class Food {
public:
    explicit Food(const Map& map);
    ~Food() = default;
    
    // Generate food at a random position on the map
    void generate();
    
    // Consume the food (e.g., when snake eats it)
    void consume();
    
    // Get the current position of the food
    Position getPosition() const;
    
    // Check if the food is currently alive (available for consumption)
    bool isAlive() const;
    
    // Set the food's position (for testing purposes)
    void setPosition(const Position& pos);

private:
    Position position_;  // The food's current position
    bool alive_;         // Whether the food is currently available
    const Map& map_;     // Reference to the game map
    
    // Helper function to generate a random valid position
    Position generateRandomPosition() const;
};

#endif // FOOD_H