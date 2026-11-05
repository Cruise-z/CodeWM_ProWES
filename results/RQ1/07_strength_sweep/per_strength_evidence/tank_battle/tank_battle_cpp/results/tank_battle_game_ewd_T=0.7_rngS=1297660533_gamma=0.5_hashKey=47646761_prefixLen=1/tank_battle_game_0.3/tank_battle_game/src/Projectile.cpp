#include "Projectile.h"
#include "Tank.h"
#include <utility>

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(float x, float y)
    : x_(x),
      y_(y) {}

/**
 * @brief Moves the projectile to a new position.
 * 
 * @param x The new x-coordinate
 * @param y The new y-coordinate
 */
void Projectile::move(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Moves the projectile by a relative amount.
 * 
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Projectile::move_by(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Checks if this projectile collides with a given tank.
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    auto tank_pos = tank.getPosition();
    return (x_ == tank_pos.first && y_ == tank_pos.second);
}

/**
 * @brief Gets the current position of the projectile.
 * 
 * @return A pair containing the x and y coordinates
 */
std::pair<float, float> Projectile::getPosition() const {
    return std::make_pair(x_, y_);
}