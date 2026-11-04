#include "Brick.h"

/**
 * @brief Construct a new Brick object with default position and state
 * 
 * Initializes the brick at position (0, 0) and sets it as not destroyed
 */
Brick::Brick()
    : x_(0), y_(0), destroyed_(false) {}

/**
 * @brief Destroy the Brick object
 */
Brick::~Brick() = default;

/**
 * @brief Get the current X position of the brick
 * 
 * @return int The X coordinate
 */
int Brick::getPositionX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return int The Y coordinate
 */
int Brick::getPositionY() const {
    return y_;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x The new X coordinate
 * @param y The new Y coordinate
 */
void Brick::setPosition(int x, int y) {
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
 * Marks the brick as destroyed. This method should be called when the brick
 * is hit by the ball.
 */
void Brick::destroy() {
    destroyed_ = true;
}