#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * Initializes the brick at the specified position and marks it as not destroyed
 * 
 * @param x The x coordinate of the brick's position
 * @param y The y coordinate of the brick's position
 */
Brick::Brick(float x, float y)
    : x_(x),
      y_(y),
      width_(80.0f),   // Standard brick width
      height_(30.0f),  // Standard brick height
      destroyed_(false) {}

/**
 * @brief Destroy the Brick object
 */
Brick::~Brick() = default;

/**
 * @brief Get the current x position of the brick
 * 
 * @return float The x coordinate of the brick's position
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the brick
 * 
 * @return float The y coordinate of the brick's position
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick
 * 
 * @return float The width of the brick
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return float The height of the brick
 */
float Brick::getHeight() const {
    return height_;
}

/**
 * @brief Check if the brick has been destroyed
 * 
 * @return bool True if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Mark the brick as destroyed
 * 
 * This method sets the brick's destroyed flag to true
 */
void Brick::destroy() {
    destroyed_ = true;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}