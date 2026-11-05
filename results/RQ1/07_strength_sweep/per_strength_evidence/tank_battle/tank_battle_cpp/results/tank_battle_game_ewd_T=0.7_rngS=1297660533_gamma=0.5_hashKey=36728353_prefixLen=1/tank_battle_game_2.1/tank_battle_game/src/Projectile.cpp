#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * 
 * Initializes the projectile at position 0.
 */
Projectile::Projectile() : position_(0) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile by a given distance
 * 
 * @param distance The distance to move the projectile (can be positive or negative)
 */
void Projectile::move(int distance) {
    position_ += distance;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return int The x-coordinate position of the projectile
 */
int Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile has collided with a target tank
 * 
 * @param target The tank to check collision against
 * @return true if the projectile and tank occupy the same position
 * @return false otherwise
 */
bool Projectile::check_collision(const Tank& target) const {
    return position_ == target.get_position();
}