#include "Food.h"

/**
 * @brief Construct a new Food object
 * 
 * Initializes the food at a default position (0, 0)
 */
Food::Food()
    : x_(0)
    , y_(0) {
}

/**
 * @brief Generate food at the specified position
 * 
 * @param x X coordinate where food should be generated
 * @param y Y coordinate where food should be generated
 */
void Food::generate(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the x coordinate of the food
 * 
 * @return int The x coordinate
 */
int Food::getX() const {
    return x_;
}

/**
 * @brief Get the y coordinate of the food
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