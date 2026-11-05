#include "Tank.h"
#include "Projectile.h"
#include <utility>

/**
 * @brief Construct a new Tank object with default position (0, 0)
 */
Tank::Tank() : position_(0, 0) {}

/**
 * @brief Set the position of the tank
 * @param x X coordinate
 * @param y Y coordinate
 */
void Tank::set_position(int x, int y) {
    position_ = std::make_pair(x, y);
}

/**
 * @brief Get the current position of the tank
 * @return Position as a pair of integers (x, y)
 */
std::pair<int, int> Tank::get_position() const {
    return position_;
}

/**
 * @brief Move the tank in a given direction
 * @param dx Change in X coordinate
 * @param dy Change in Y coordinate
 */
void Tank::move(int dx, int dy) {
    position_.first += dx;
    position_.second += dy;
}

/**
 * @brief Fire a projectile from the tank
 * @return Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    Projectile* projectile = new Projectile();
    projectile->set_position(position_.first, position_.second);
    return projectile;
}