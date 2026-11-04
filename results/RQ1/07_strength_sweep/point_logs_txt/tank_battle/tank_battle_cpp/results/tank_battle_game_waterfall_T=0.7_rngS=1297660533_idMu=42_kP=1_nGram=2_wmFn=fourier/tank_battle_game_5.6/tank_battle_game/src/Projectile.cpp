#include "Projectile.h"

/**
 * @brief Construct a new Projectile object at a given position
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(int x, int y) : position_(x, y) {}

/**
 * @brief Move the projectile one step forward
 */
void Projectile::move() {
    // Move projectile upwards (assuming Y increases downwards in screen coordinates)
    position_.second += 1;
}

/**
 * @brief Get the current position of the projectile
 * @return Pair of (x, y) coordinates
 */
std::pair<int, int> Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if this projectile collides with a tank
 * @param tank Reference to the tank to check against
 * @return True if collision detected, false otherwise
 */
bool Projectile::check_collision(const class Tank& tank) const {
    auto tank_pos = tank.get_position();
    return (position_.first == tank_pos.first && position_.second == tank_pos.second);
}