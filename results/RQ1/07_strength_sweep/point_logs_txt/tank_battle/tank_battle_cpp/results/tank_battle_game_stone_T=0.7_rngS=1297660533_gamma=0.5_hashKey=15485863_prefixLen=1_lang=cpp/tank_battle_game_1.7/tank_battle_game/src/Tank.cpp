#include "Tank.h"
#include "Projectile.h"
#include <memory>

/**
 * @brief Constructs a new Tank object at origin (0, 0).
 */
Tank::Tank() : position_(0, 0) {}

/**
 * @brief Destroys the Tank object.
 */
Tank::~Tank() = default;

/**
 * @brief Moves the tank to a new position.
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Tank::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Fires a projectile from the current tank position.
 * 
 * @return Unique pointer to the newly created projectile
 */
std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(position_.x, position_.y);
}

/**
 * @brief Gets the current position of the tank.
 * 
 * @return Current position as a Point structure
 */
Tank::Point Tank::get_position() const {
    return position_;
}