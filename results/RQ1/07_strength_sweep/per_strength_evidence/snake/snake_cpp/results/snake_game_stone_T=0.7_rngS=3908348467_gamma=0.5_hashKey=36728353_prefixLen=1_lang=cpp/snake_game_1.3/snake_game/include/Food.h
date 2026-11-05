#ifndef FOOD_H
#define FOOD_H

#include <utility>

// Forward declaration to avoid circular dependency
class Map;

class Food {
public:
    // Constructor initializes food with default position
    Food();
    
    // Deleted copy constructor and assignment operator
    Food(const Food&) = delete;
    Food& operator=(const Food&) = delete;
    
    // Generate food at a random position on the map
    void generate(const Map& map);
    
    // Consume the food (typically called when snake eats it)
    void consume();
    
    // Get the current position of the food
    std::pair<int, int> getPosition() const;
    
    // Set the position of the food
    void setPosition(std::pair<int, int> position);
    
    // Check if food is currently active (has not been consumed)
    bool isActive() const;

private:
    // Position of the food on the map
    std::pair<int, int> position_;
    
    // Flag indicating whether food is currently active
    bool active_;
};

#endif // FOOD_H