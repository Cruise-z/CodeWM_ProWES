#include "Food.h"
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at position (0, 0).
 */
Food::Food() : x_(0), y_(0) {}

/**
 * @brief Generates food at a random position within the given dimensions.
 * 
 * @param width The width of the game map.
 * @param height The height of the game map.
 */
void Food::generate(int width, int height) {
    // Create a random device and generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Create distributions for x and y coordinates
    std::uniform_int_distribution<> x_dist(0, width - 1);
    std::uniform_int_distribution<> y_dist(0, height - 1);
    
    // Generate random positions
    x_ = x_dist(gen);
    y_ = y_dist(gen);
}

/**
 * @brief Gets the current x position of the food.
 * 
 * @return The x coordinate of the food.
 */
int Food::getX() const {
    return x_;
}

/**
 * @brief Gets the current y position of the food.
 * 
 * @return The y coordinate of the food.
 */
int Food::getY() const {
    return y_;
}

/**
 * @brief Sets the position of the food.
 * 
 * @param x The new x coordinate.
 * @param y The new y coordinate.
 */
void Food::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}