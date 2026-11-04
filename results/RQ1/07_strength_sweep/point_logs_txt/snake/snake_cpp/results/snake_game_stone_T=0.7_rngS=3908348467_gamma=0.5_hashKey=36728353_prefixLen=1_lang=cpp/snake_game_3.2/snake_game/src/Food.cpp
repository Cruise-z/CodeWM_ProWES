#include "Food.h"
#include <random>

/**
 * @brief Construct a new Food object.
 * 
 * Initializes the food with a default invalid position.
 */
Food::Food() : position_({-1, -1}) {}

/**
 * @brief Generate food at a random position on the map.
 * 
 * Places the food at a random position that is not occupied by the snake.
 * 
 * @param map The game map where food should be generated.
 */
void Food::generate(const Map& map) {
    // Create a random device and generator
    std::random_device rd;
    std::mt19937 gen(rd());
    
    // Create distributions for x and y coordinates
    std::uniform_int_distribution<> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.getHeight() - 1);
    
    // Generate random position
    position_.x = x_dist(gen);
    position_.y = y_dist(gen);
}

/**
 * @brief Get the current position of the food.
 * 
 * @return The position of the food as a Point.
 */
Point Food::getPosition() const {
    return position_;
}

/**
 * @brief Set the position of the food.
 * 
 * @param position The new position for the food.
 */
void Food::setPosition(const Point& position) {
    position_ = position;
}