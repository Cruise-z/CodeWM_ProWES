#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * Initializes the brick with default position (0, 0), 
 * default dimensions (width: 80, height: 20), and 
 * sets it as not destroyed.
 */
Brick::Brick() 
    : x_(0.0f), y_(0.0f), width_(80.0f), height_(20.0f), destroyed_(false) {}

/**
 * @brief Construct a new Brick object with custom parameters
 * 
 * @param x X coordinate of the brick's position
 * @param y Y coordinate of the brick's position
 * @param width Width of the brick
 * @param height Height of the brick
 */
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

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
 * @return true if the brick is destroyed
 * @return false if the brick is intact
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick
 * should not be rendered or interacted with.
 */
void Brick::destroy() {
    destroyed_ = true;
}