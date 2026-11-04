#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * Initializes the brick at the specified position and sets it as not destroyed.
 * 
 * @param x The x coordinate of the brick's position
 * @param y The y coordinate of the brick's position
 */
Brick::Brick(int x, int y) : position(x, y), destroyed(false) {}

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
 * @brief Check if the brick is destroyed
 * 
 * @return true If the brick has been destroyed
 * @return false If the brick is still intact
 */
bool Brick::isDestroyed() const {
    return destroyed;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed.
 */
void Brick::destroy() {
    destroyed = true;
}