#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * Initializes the brick with default position (0, 0) and size (50, 20).
 */
Brick::Brick() : x_(0.0f), y_(0.0f), width_(50.0f), height_(20.0f), destroyed_(false) {}

/**
 * @brief Get the current X position of the brick
 * 
 * @return float X coordinate
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return float Y coordinate
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick
 * 
 * @return float Width
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return float Height
 */
float Brick::getHeight() const {
    return height_;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Check if the brick is destroyed
 * 
 * @return bool True if destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed.
 */
void Brick::destroy() {
    destroyed_ = true;
}