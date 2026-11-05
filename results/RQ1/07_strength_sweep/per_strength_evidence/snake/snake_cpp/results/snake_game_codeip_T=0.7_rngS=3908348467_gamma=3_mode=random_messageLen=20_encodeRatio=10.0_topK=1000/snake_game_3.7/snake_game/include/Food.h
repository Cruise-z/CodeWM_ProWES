#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <cstdlib>
#include <ctime>

// Structure to represent a position on the game grid
struct Position {
    int32_t x;
    int32_t y;
};

class Food {
public:
    // Constructor initializes food at a random position
    explicit Food();
    
    // Default destructor
    ~Food() = default;
    
    // Generate food at a random position
    Position generate();
    
    // Consume the food and return whether it was successfully consumed
    bool consume();
    
    // Get the current position of the food
    Position get_position() const;
    
    // Check if food is currently present
    bool is_present() const;

private:
    // Position of the food
    Position position_;
    
    // Flag indicating whether food is currently present
    bool is_present_;
    
    // Generate a random position within the given bounds
    Position generate_random_position(int32_t width, int32_t height);
};

#endif // FOOD_H