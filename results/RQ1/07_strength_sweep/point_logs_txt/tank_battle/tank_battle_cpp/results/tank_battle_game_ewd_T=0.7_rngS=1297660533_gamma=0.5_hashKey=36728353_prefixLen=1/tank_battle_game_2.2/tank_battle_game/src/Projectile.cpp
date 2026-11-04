#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile() : position_(0) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() {}

/**
 * @brief Move the projectile by a given distance
 * 
 * @param distance The distance to move the projectile (can be positive or negative)
 */
void Projectile::move(int distance) {
    position_ += distance;
}

/**
 * @brief Check if the projectile has collided with a tank
 * 
 * @param tank The tank to check collision against
 * @return true If the projectile and tank are at the same position
 * @return false If the projectile and tank are at different positions
 */
bool Projectile::check_collision(const Tank& tank) const {
    return position_ == tank.get_position();
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return int The x-coordinate position of the projectile
 */
int Projectile::get_position() const {
    return position_;
}