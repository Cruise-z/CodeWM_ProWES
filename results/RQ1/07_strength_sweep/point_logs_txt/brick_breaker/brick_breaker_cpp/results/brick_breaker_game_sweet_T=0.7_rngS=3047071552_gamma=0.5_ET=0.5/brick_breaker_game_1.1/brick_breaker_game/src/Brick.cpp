#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * Initializes the brick with default position (0, 0) and active state
 */
Brick::Brick()
    : x_(0.0f),
      y_(0.0f),
      is_active_(true) {}

/**
 * @brief Destroy the Brick object
 */
Brick::~Brick() = default;

/**
 * @brief Get the current X position of the brick
 * 
 * @return float The X coordinate of the brick's position
 */
float Brick::getPositionX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return float The Y coordinate of the brick's position
 */
float Brick::getPositionY() const {
    return y_;
}

/**
 * @brief Set the brick's position
 * 
 * @param x The new X coordinate
 * @param y The new Y coordinate
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Check if the brick is currently active
 * 
 * @return true if the brick is active and visible
 * @return false if the brick has been destroyed
 */
bool Brick::isActive() const {
    return is_active_;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed, making it inactive and invisible.
 */
void Brick::destroy() {
    is_active_ = false;
}