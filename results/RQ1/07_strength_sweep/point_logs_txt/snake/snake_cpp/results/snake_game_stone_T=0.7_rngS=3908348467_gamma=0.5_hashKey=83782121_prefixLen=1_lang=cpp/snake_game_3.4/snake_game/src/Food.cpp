#include "Food.h"

/**
 * @brief Construct a new Food object
 * 
 * Initializes the food at position (0, 0)
 */
Food::Food()
    : x_(0), y_(0) {
}

/**
 * @brief Destroy the Food object
 */
Food::~Food() = default;

/**
 * @brief Generate food at the specified position
 * 
 * @param x X coordinate for food placement
 * @param y Y coordinate for food placement
 */
void Food::generate(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the current x position of the food
 * 
 * @return int The x coordinate
 */
int Food::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the food
 * 
 * @return int The y coordinate
 */
int Food::getY() const {
    return y_;
}

/**
 * @brief Set the position of the food
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Food::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}