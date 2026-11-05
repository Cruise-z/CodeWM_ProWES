#include "Tank.h"
#include "Projectile.h"
#include <utility>

/**
 * @brief Construct a new Tank object at the origin (0, 0).
 */
Tank::Tank() : x_(0), y_(0) {}

/**
 * @brief Destroy the Tank object.
 */
Tank::~Tank() {}

/**
 * @brief Move the tank to a new position.
 * 
 * @param x The x-coordinate of the new position
 * @param y The y-coordinate of the new position
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the current position of the tank.
 * 
 * @return A pair representing the tank's current (x, y) coordinates
 */
std::pair<int, int> Tank::get_position() const {
    return std::make_pair(x_, y_);
}

/**
 * @brief Fire a projectile from the tank's current position.
 * 
 * @return A pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    return new Projectile(x_, y_);
}