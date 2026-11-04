#include "Projectile.h"
#include "Tank.h"
#include <utility>

/**
 * @brief Construct a new Projectile object with default position (0, 0)
 */
Projectile::Projectile() : position_(0, 0) {}

/**
 * @brief Set the position of the projectile
 * @param x X coordinate
 * @param y Y coordinate
 */
void Projectile::set_position(int x, int y) {
    position_ = std::make_pair(x, y);
}

/**
 * @brief Get the current position of the projectile
 * @return Position as a pair of integers (x, y)
 */
std::pair<int, int> Projectile::get_position() const {
    return position_;
}

/**
 * @brief Move the projectile in a given direction
 * @param dx Change in X coordinate
 * @param dy Change in Y coordinate
 */
void Projectile::move(int dx, int dy) {
    position_.first += dx;
    position_.second += dy;
}

/**
 * @brief Check if this projectile collides with another tank
 * @param other_tank The tank to check collision against
 * @return True if collision detected, false otherwise
 */
bool Projectile::check_collision(const Tank& other_tank) const {
    auto tank_position = other_tank.get_position();
    return (position_.first == tank_position.first && 
            position_.second == tank_position.second);
}