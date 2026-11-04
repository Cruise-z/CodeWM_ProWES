#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include "Map.h"
#include <random>

class Food {
public:
    // Constructor
    Food();
    
    // Destructor
    ~Food() = default;
    
    // Deleted copy constructor and assignment operator to prevent copying
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at a random position on the map
    void generate(const Map& map);
    
    // Consume the food (typically called when snake eats it)
    void consume();
    
    // Get the current position of the food
    Point getPosition() const;
    
    // Set the position of the food
    void setPosition(const Point& position);
    
    // Check if food is currently available (not consumed)
    bool isAvailable() const;

private:
    // Position of the food
    Point position_;
    
    // Flag indicating whether food is available for consumption
    bool is_available_;
    
    // Random number generator for food placement
    static std::mt19937 rng_;
};

#endif // FOOD_H