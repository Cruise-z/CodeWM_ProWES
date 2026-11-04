#include "Tank.h"
#include "Projectile.h"
#include <memory>

/**
 * @brief Construct a new Tank object at origin (0, 0)
 */
Tank::Tank() : position_{0, 0} {}

/**
 * @brief Move the tank to a new position
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Tank::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Get the current position of the tank
 * 
 * @return Position The current position
 */
Position Tank::get_position() const {
    return position_;
}

/**
 * @brief Fire a projectile from the tank's current position
 * 
 * @return std::unique_ptr<Projectile> A pointer to the newly created projectile
 */
std::unique_ptr<Projectile> Tank::fire() {
    // Create a new projectile at the tank's current position
    auto projectile = std::make_unique<Projectile>();
    projectile->move(position_.x, position_.y);
    return projectile;
}