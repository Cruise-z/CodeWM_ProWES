#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * Initializes the brick with default position and state
 */
Brick::Brick()
    : x_(700.0f),      // Default right position
      y_(250.0f),      // Default center position vertically
      width_(50.0f),   // Default width
      height_(20.0f),  // Default height
      destroyed_(false) { // Default not destroyed
}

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
 * Marks the brick as destroyed. Once destroyed, the brick should
 * no longer participate in collision detection or rendering.
 */
void Brick::destroy() {
    destroyed_ = true;
}

/**
 * @brief Set the x position of the brick
 * 
 * @param x The new x coordinate for the brick
 */
void Brick::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the y position of the brick
 * 
 * @param y The new y coordinate for the brick
 */
void Brick::setY(float y) {
    y_ = y;
}