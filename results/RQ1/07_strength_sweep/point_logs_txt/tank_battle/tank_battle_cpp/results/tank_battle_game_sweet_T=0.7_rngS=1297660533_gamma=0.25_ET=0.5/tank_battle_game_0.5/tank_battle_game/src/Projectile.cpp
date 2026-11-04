#include "Projectile.h"
#include "Tank.h"
#include <utility>

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(float x, float y) : x_(x), y_(y) {}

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
 * @brief Checks if this projectile collides with a given tank.
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    auto tank_pos = tank.get_position();
    return (x_ == tank_pos.first && y_ == tank_pos.second);
}

/**
 * @brief Gets the current position of the projectile.
 * 
 * @return A pair containing the x and y coordinates
 */
std::pair<float, float> Projectile::get_position() const {
    return std::make_pair(x_, y_);
}