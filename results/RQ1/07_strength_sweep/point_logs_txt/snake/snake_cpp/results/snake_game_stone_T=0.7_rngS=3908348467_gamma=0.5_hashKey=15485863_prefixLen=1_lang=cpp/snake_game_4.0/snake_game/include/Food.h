#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <utility>

// Structure to represent a position on the game grid
struct Position {
    int x;
    int y;
    
    // Default constructor
    Position() : x(0), y(0) {}
    
    // Parameterized constructor
    Position(int x, int y) : x(x), y(y) {}
};

class Food {
public:
    // Constructor initializes food with default position
    Food();
    
    // Generate food at a random position within the given bounds
    void generate(int map_width, int map_height);
    
    // Consume the food (typically called when snake eats it)
    void consume();
    
    // Get current position of the food
    Position getPosition() const;
    
    // Set position of the food
    void setPosition(const Position& pos);
    
    // Check if food is currently active (not consumed)
    bool isActive() const;

private:
    // Position of the food
    Position position_;
    
    // Flag indicating whether food is currently active
    bool active_;
};

#endif // FOOD_H