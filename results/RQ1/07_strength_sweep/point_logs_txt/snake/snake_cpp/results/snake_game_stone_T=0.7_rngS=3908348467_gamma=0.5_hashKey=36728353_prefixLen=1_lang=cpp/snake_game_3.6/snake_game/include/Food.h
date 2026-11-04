#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include "Snake.h"
#include <random>

class Food {
public:
    // Constructor
    Food();
    
    // Destructor
    ~Food() = default;
    
    // Deleted copy constructor and assignment operator
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at a random position on the map that doesn't overlap with the snake
    void generate(const Map& map, const Snake& snake);
    
    // Get the current position of the food
    Point getPosition() const;
    
    // Check if the food has been consumed (by checking if it's at a position where the snake is)
    bool isConsumed(const Snake& snake) const;
    
    // Consume the food (reset its position)
    void consume();

private:
    // Position of the food
    Point position_;
    
    // Random number generator for food placement
    std::mt19937 rng_;
};

#endif // FOOD_H