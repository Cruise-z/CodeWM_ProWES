#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * Initializes the brick at the specified position with default dimensions.
 * 
 * @param x The x coordinate of the brick's top-left corner
 * @param y The y coordinate of the brick's top-left corner
 */
Brick::Brick(int x, int y) 
    : position(x, y), 
      width(80), 
      height(20), 
      destroyed(false) {}

/**
 * @brief Get the current position of the brick
 * 
 * @return std::pair<int, int> The (x, y) position of the brick
 */
std::pair<int, int> Brick::getPosition() const {
    return position;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x The x coordinate
 * @param y The y coordinate
 */
void Brick::setPosition(int x, int y) {
    position.first = x;
    position.second = y;
}

/**
 * @brief Check if the brick has been destroyed
 * 
 * @return true if the brick is destroyed
 * @return false if the brick is still intact
 */
bool Brick::isDestroyed() const {
    return destroyed;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
 */
void Brick::destroy() {
    destroyed = true;
}