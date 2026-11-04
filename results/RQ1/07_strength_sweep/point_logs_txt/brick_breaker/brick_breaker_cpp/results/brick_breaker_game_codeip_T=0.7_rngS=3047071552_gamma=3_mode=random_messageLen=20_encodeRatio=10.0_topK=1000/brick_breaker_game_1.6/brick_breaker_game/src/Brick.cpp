#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * Initializes the brick at the specified position with default dimensions
 * and sets it as not destroyed
 * 
 * @param x X coordinate of the brick's position
 * @param y Y coordinate of the brick's position
 */
Brick::Brick(int x, int y)
    : x_(x),
      y_(y),
      width_(80),   // Default brick width
      height_(20),  // Default brick height
      destroyed_(false) {
}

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
 * @brief Get the width of the brick
 * 
 * @return int The width
 */
int Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return int The height
 */
int Brick::getHeight() const {
    return height_;
}

/**
 * @brief Check if the brick has been destroyed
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
 * Sets the destroyed flag to true
 */
void Brick::destroy() {
    destroyed_ = true;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}