#include "Brick.h"

/**
 * @brief Construct a new Brick object with default settings
 * 
 * Initializes the brick at the specified position with
 * default size and sets it as not destroyed.
 * 
 * @param x X coordinate of the brick's position
 * @param y Y coordinate of the brick's position
 */
Brick::Brick(float x, float y) 
    : x_(x),
      y_(y),
      width_(80.0f),
      height_(20.0f),
      destroyed_(false) {}

/**
 * @brief Get the current X position of the brick
 * 
 * @return float The X coordinate
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return float The Y coordinate
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick
 * 
 * @return float The width
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return float The height
 */
float Brick::getHeight() const {
    return height_;
}

/**
 * @brief Check if the brick is destroyed
 * 
 * @return bool True if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick
 * should no longer be rendered or interacted with.
 */
void Brick::destroy() {
    destroyed_ = true;
}

/**
 * @brief Reset the brick to its initial state
 * 
 * Sets the brick back to its original position and marks it
 * as not destroyed.
 */
void Brick::reset() {
    destroyed_ = false;
}