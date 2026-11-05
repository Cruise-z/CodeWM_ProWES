#include "Brick.h"

/**
 * @brief Construct a new Brick object with default properties
 * 
 * Initializes the brick at a specified position with default dimensions
 * and sets it as not destroyed.
 */
Brick::Brick()
    : x_(0.0f),
      y_(0.0f),
      width_(50.0f),
      height_(20.0f),
      destroyed_(false) {}

/**
 * @brief Construct a new Brick object with custom properties
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param width Brick width
 * @param height Brick height
 */
Brick::Brick(float x, float y, float width, float height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      destroyed_(false) {}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick should
 * no longer be rendered or participate in collision detection.
 */
void Brick::destroy() {
    destroyed_ = true;
}

/**
 * @brief Check if the brick is destroyed
 * 
 * @return true if the brick is destroyed
 * @return false if the brick is still active
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Get the current X position of the brick
 * 
 * @return float X position
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return float Y position
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the brick's width
 * 
 * @return float Width
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the brick's height
 * 
 * @return float Height
 */
float Brick::getHeight() const {
    return height_;
}

/**
 * @brief Set the brick's X position
 * 
 * @param x New X position
 */
void Brick::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the brick's Y position
 * 
 * @param y New Y position
 */
void Brick::setY(float y) {
    y_ = y;
}

/**
 * @brief Set the brick's position
 * 
 * @param x New X position
 * @param y New Y position
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}