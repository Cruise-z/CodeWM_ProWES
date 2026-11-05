#include "Brick.h"
#include <utility>

/**
 * @brief Construct a new Brick object
 * 
 * Initializes the brick with default position (0, 0), width (50), height (20),
 * and sets it as not destroyed.
 */
Brick::Brick() : x_(0.0), y_(0.0), width_(50.0), height_(20.0), destroyed_(false) {}

/**
 * @brief Get the current position of the brick
 * 
 * @return std::pair<double, double> The (x, y) position of the brick
 */
std::pair<double, double> Brick::getPosition() const {
    return std::make_pair(x_, y_);
}

/**
 * @brief Set the position of the brick
 * 
 * @param x The new X coordinate
 * @param y The new Y coordinate
 */
void Brick::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Check if the brick is destroyed
 * 
 * @return true if the brick is destroyed
 * @return false if the brick is intact
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
 */
void Brick::destroy() {
    destroyed_ = true;
}