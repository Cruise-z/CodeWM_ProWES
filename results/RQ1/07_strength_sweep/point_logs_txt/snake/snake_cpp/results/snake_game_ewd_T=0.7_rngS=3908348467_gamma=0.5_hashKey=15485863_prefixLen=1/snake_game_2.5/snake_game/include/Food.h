#ifndef FOOD_H
#define FOOD_H

#include "Snake.h"
#include <cstdint>

class Food {
public:
    // Constructor initializes food at a random position
    Food();
    
    // Destructor
    ~Food() = default;
    
    // Deleted copy constructor and assignment operator
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate new food position
    void generate(const Map& map, const Snake& snake);
    
    // Consume the food (called when snake eats it)
    void consume();
    
    // Get the current position of the food
    Point getPosition() const;
    
    // Set the position of the food
    void setPosition(const Point& pos);
    
    // Check if food is currently active (not consumed)
    bool isActive() const;

private:
    // Position of the food
    Point position_;
    
    // Flag indicating if food is active
    bool active_;
};

#endif // FOOD_H