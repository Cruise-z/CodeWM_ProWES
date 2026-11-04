#include "Projectile.h"
#include "Tank.h"

/**
 * @brief Construct a new Projectile object
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(int x, int y) : position_{x, y} {}

/**
 * @brief Move the projectile one step forward
 * 
 * The projectile moves upward (positive y direction) by default.
 */
void Projectile::move() {
    position_.y += 1;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return Position Current position of the projectile
 */
Position Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile collides with a tank
 * 
 * @param tank Reference to the tank to check collision against
 * @return true If collision occurs
 * @return false If no collision occurs
 */
bool Projectile::check_collision(const Tank& tank) const {
    Position tank_pos = tank.get_position();
    return (position_.x == tank_pos.x && position_.y == tank_pos.y);
}