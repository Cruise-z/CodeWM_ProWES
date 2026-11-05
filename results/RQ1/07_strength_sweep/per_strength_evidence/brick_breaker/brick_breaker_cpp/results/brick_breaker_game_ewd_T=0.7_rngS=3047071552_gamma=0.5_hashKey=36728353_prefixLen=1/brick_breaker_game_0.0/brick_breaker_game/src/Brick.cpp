#include "Brick.h"

/**
 * @brief Construct a new Brick object with default position and size
 * 
 * @param x The x coordinate of the brick's position
 * @param y The y coordinate of the brick's position
 */
Brick::Brick(float x, float y) : x_(x), y_(y), destroyed_(false) {}

/**
 * @brief Destroy the Brick object
 */
Brick::~Brick() = default;

/**
 * @brief Set the brick's position
 * 
 * @param x The x coordinate of the brick's position
 * @param y The y coordinate of the brick's position
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the brick's x position
 * 
 * @return float The x coordinate of the brick's position
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the brick's y position
 * 
 * @return float The y coordinate of the brick's position
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the brick's width
 * 
 * @return float The width of the brick
 */
float Brick::getWidth() const {
    return WIDTH_;
}

/**
 * @brief Get the brick's height
 * 
 * @return float The height of the brick
 */
float Brick::getHeight() const {
    return HEIGHT_;
}

/**
 * @brief Check if the brick is destroyed
 * 
 * @return true if the brick is destroyed
 * @return false if the brick is active
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick should not be rendered or collide.
 */
void Brick::destroy() {
    destroyed_ = true;
}