#include "Food.h"
#include <random>

/**
 * @brief Construct a new Food object
 */
Food::Food()
    : x_(0),
      y_(0) {
}

/**
 * @brief Generate food at a random position within the given map dimensions
 * 
 * @param width The width of the game map
 * @param height The height of the game map
 */
void Food::generate(int width, int height) {
    // Create random device and generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Create distribution for x and y coordinates
    std::uniform_int_distribution<> xDist(0, width - 1);
    std::uniform_int_distribution<> yDist(0, height - 1);
    
    // Generate random position
    x_ = xDist(gen);
    y_ = yDist(gen);
}

/**
 * @brief Consume the food (currently does nothing, but can be extended)
 */
void Food::consume() {
    // Currently does nothing, but can be extended to handle consumption logic
    // For example, could reset food position or trigger score updates
}

/**
 * @brief Get the food's current x position
 * 
 * @return int The x coordinate of the food
 */
int Food::getX() const {
    return x_;
}

/**
 * @brief Get the food's current y position
 * 
 * @return int The y coordinate of the food
 */
int Food::getY() const {
    return y_;
}