#ifndef FOOD_H
#define FOOD_H

#include <utility>
#include <random>

// Forward declaration to avoid circular dependencies
class Map;

class Food {
private:
    std::pair<int, int> position;  // Position of the food item
    std::mt19937 rng;              // Random number generator for food placement

public:
    // Constructor initializes food at a random position
    explicit Food(const Map& map);
    
    // Destructor
    ~Food() = default;
    
    // Generate new food at a random position that doesn't collide with snake
    void generate(const Map& map, const std::vector<std::pair<int, int>>& snakeBody);
    
    // Consume the food (called when snake eats it)
    void consume();
    
    // Get the current position of the food
    std::pair<int, int> getPosition() const;
    
    // Check if food has been consumed
    bool isConsumed() const;
    
    // Reset food to initial state
    void reset(const Map& map);
};

#endif // FOOD_H