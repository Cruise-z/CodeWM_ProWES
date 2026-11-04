#include "Food.h"

/**
 * @brief Construct a new Food object
 * 
 * Initializes the food at position (0, 0)
 */
Food::Food()
    : x_(0), y_(0), active_(false) {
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
    active_ = true;
}

/**
 * @brief Consume the food (typically called when snake eats it)
 */
void Food::consume() {
    active_ = false;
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
 * @brief Check if food is currently active/visible
 * 
 * @return true if food exists
 * @return false if food has been consumed
 */
bool Food::isActive() const {
    return active_;
}