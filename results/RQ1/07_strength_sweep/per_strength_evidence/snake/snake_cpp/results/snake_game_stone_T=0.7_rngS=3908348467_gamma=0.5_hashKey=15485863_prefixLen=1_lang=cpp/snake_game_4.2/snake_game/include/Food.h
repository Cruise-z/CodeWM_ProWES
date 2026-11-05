#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <random>

// Structure to represent a position on the game grid
struct Position;

class Food {
public:
    // Constructor initializes the food with a default position
    Food();
    
    // Destructor
    ~Food() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at a random position on the map
    void generate(int map_width, int map_height);
    
    // Consume the food (move to a new position)
    void consume();
    
    // Get the current position of the food
    Position getPosition() const;
    
    // Check if the food is at the specified position
    bool isAtPosition(const Position& pos) const;
    
    // Set the position of the food
    void setPosition(const Position& pos);

private:
    // Position of the food
    Position position_;
    
    // Random number generator for food placement
    std::mt19937 rng_;
    
    // Random device for seeding the generator
    std::random_device rd_;
};

#endif // FOOD_H