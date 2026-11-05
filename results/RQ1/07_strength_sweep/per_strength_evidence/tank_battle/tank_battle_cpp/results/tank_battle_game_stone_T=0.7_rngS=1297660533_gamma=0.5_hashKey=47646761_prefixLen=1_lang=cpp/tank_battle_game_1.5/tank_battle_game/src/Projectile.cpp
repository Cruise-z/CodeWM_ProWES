#include "Projectile.h"
#include "Tank.h"

/**
 * @brief Construct a new Projectile object
 * 
 * @param x Initial x position
 * @param y Initial y position
 */
Projectile::Projectile(int x, int y)
    : x_(x), y_(y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile to a new position
 * 
 * @param x New x position
 * @param y New y position
 */
void Projectile::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Check if this projectile collides with a tank
 * 
 * @param tank Reference to the tank to check collision against
 * @return true If collision is detected
 * @return false If no collision is detected
 */
bool Projectile::check_collision(const Tank& tank) const {
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Get the current x position of the projectile
 * 
 * @return int X position
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y position of the projectile
 * 
 * @return int Y position
 */
int Projectile::get_y() const {
    return y_;
}