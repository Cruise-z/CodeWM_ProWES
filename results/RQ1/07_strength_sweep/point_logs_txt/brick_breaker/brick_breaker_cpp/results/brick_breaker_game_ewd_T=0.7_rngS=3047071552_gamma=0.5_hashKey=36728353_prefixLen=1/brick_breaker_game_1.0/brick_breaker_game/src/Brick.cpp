#include "Brick.h"

/**
 * @brief Construct a new Brick object with default values
 */
Brick::Brick()
    : x_position(0),
      y_position(0),
      width(40),
      height(20),
      destroyed(false) {}

/**
 * @brief Destroy the Brick object
 */
Brick::~Brick() = default;

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick
 * should no longer be rendered or participate in collisions.
 */
void Brick::destroy() {
    destroyed = true;
}

/**
 * @brief Check if the brick is destroyed
 * 
 * @return true if the brick has been destroyed
 * @return false if the brick is still intact
 */
bool Brick::isDestroyed() const {
    return destroyed;
}

/**
 * @brief Get the current X position of the brick
 * 
 * @return int The X coordinate
 */
int Brick::getPositionX() const {
    return x_position;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return int The Y coordinate
 */
int Brick::getPositionY() const {
    return y_position;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Brick::setPosition(int x, int y) {
    x_position = x;
    y_position = y;
}

/**
 * @brief Get the width of the brick
 * 
 * @return int The width
 */
int Brick::getWidth() const {
    return width;
}

/**
 * @brief Get the height of the brick
 * 
 * @return int The height
 */
int Brick::getHeight() const {
    return height;
}