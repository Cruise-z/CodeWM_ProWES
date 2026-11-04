#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx X velocity component
 * @param dy Y velocity component
 */
Projectile::Projectile(float x, float y, float dx, float dy)
    : position_{x, y}, velocity_{dx, dy} {}

/**
 * @brief Move the projectile according to its velocity
 */
void Projectile::move() {
    position_.x += velocity_.x;
    position_.y += velocity_.y;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return Position as a struct with x and y coordinates
 */
Projectile::Position Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if this projectile collides with a tank
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const class Tank& tank) const {
    auto tank_pos = tank.get_position();
    return (position_.x == tank_pos.x && position_.y == tank_pos.y);
}