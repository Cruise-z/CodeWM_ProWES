#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <random>

// Structure to represent a position on the game grid
struct Position {
    int16_t x;
    int16_t y;
};

class Food {
public:
    // Constructor
    Food();
    
    // Delete copy constructor and assignment operator to prevent copying
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at a random position
    Position generate();
    
    // Consume the food and return true if food was available
    bool consume();
    
    // Get current position of the food
    Position get_position() const;
    
    // Check if food is currently present
    bool is_available() const;

private:
    // Position of the food
    Position position_;
    
    // Flag indicating if food is currently available
    bool is_available_;
    
    // Random number generator for food placement
    std::mt19937 rng_;
    
    // Uniform distribution for generating random positions
    std::uniform_int_distribution<int16_t> x_dist_;
    std::uniform_int_distribution<int16_t> y_dist_;
};

#endif // FOOD_H