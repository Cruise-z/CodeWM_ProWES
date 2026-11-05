#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include <cstdlib>
#include <ctime>

class Food {
public:
    // Constructor
    Food();
    
    // Destructor
    ~Food() = default;
    
    // Deleted copy constructor and assignment operator
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at a random position on the map
    void Generate(std::size_t map_width, std::size_t map_height);
    
    // Consume the food (e.g., when snake eats it)
    void Consume();
    
    // Get the current position of the food
    const Point& GetPosition() const;
    
    // Check if food is currently available
    bool IsAvailable() const;

private:
    // Position of the food
    Point position_;
    
    // Flag indicating if food is currently available
    bool is_available_;
};

#endif // FOOD_H