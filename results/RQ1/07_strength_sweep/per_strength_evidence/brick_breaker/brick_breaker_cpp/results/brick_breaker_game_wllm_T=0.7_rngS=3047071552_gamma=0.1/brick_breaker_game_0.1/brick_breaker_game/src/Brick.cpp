#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * Initializes the brick with default position and sets it as active.
 * 
 * @param x The x-coordinate of the brick's position
 * @param y The y-coordinate of the brick's position
 */
Brick::Brick(float x, float y)
    : x_(x), y_(y), destroyed_(false) {}

/**
 * @brief Destroy the Brick object
 */
Brick::~Brick() = default;

/**
 * @brief Get the brick's x-coordinate position
 * 
 * @return float The x-coordinate of the brick's position
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the brick's y-coordinate position
 * 
 * @return float The y-coordinate of the brick's position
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
    return width_;
}

/**
 * @brief Get the brick's height
 * 
 * @return float The height of the brick
 */
float Brick::getHeight() const {
    return height_;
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
 * Marks the brick as destroyed. Once destroyed, the brick should not
 * participate in collision detection or rendering.
 */
void Brick::destroy() {
    destroyed_ = true;
}