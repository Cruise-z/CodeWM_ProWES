#include "Food.h"
#include <random>

// Constructor implementation
Food::Food() 
    : position_({0, 0}) {
    // Initialize food with a default position
    // The actual position will be set by generate() method
}

// Generate food at a random position on the map
void Food::generate(int width, int height) {
    // Create random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, width - 1);
    std::uniform_int_distribution<> dis_y(0, height - 1);
    
    // Generate random position within map boundaries
    position_ = {dis_x(gen), dis_y(gen)};
}

// Check if the food has been consumed by the snake
bool Food::consume(const std::pair<int, int>& snakeHead) const {
    // Check if snake head position matches food position
    return (snakeHead == position_);
}

// Get the current position of the food
std::pair<int, int> Food::getPosition() const {
    return position_;
}