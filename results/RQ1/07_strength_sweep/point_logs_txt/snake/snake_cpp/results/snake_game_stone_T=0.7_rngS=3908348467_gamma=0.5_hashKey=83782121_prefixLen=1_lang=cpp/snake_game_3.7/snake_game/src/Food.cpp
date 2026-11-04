#include "Food.h"
#include <utility>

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
 * @brief Generate food at specified position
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
 * @brief Consume the food
 * 
 * This method marks the food as consumed and resets its position.
 */
void Food::consume() {
    active_ = false;
}

/**
 * @brief Get the current x position of the food
 * 
 * @return int Current x position
 */
int Food::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the food
 * 
 * @return int Current y position
 */
int Food::getY() const {
    return y_;
}

/**
 * @brief Check if food is currently active (not consumed)
 * 
 * @return true if food is active
 * @return false if food has been consumed
 */
bool Food::isActive() const {
    return active_;
}