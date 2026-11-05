#include "Tank.h"

/**
 * @brief Construct a new Tank object.
 * 
 * Initializes the tank at the origin (0, 0).
 */
Tank::Tank() : position_(0, 0) {}

/**
 * @brief Move the tank by the specified offset.
 * 
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Tank::move(int dx, int dy) {
    position_.first += dx;
    position_.second += dy;
}

/**
 * @brief Get the current position of the tank.
 * 
 * @return std::pair<int, int> The x and y coordinates of the tank
 */
std::pair<int, int> Tank::get_position() const {
    return position_;
}