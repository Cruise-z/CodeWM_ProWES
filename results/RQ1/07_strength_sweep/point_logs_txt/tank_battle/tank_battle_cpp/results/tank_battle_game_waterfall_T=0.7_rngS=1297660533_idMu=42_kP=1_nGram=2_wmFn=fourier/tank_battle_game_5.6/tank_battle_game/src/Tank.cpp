#include "Tank.h"

/**
 * @brief Construct a new Tank object at position (0, 0)
 */
Tank::Tank() : position_(0, 0) {}

/**
 * @brief Move the tank to a new position
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Tank::move(int x, int y) {
    position_.first = x;
    position_.second = y;
}

/**
 * @brief Get the current position of the tank
 * @return Pair of (x, y) coordinates
 */
std::pair<int, int> Tank::get_position() const {
    return position_;
}

/**
 * @brief Fire a projectile from the tank's current position
 * @return Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    return new Projectile(position_.first, position_.second);
}