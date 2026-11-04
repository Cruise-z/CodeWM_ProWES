#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx Velocity in x direction
 * @param dy Velocity in y direction
 */
Projectile::Projectile(float x, float y, float dx, float dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile based on its velocity
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Get the current x coordinate of the projectile
 * @return Current x coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * @return Current y coordinate
 */
float Projectile::get_y() const {
    return y_;
}

/**
 * @brief Check if the projectile collides with a tank
 * @param tank Reference to the tank to check collision against
 * @return True if collision occurs, false otherwise
 */
bool Projectile::check_collision(const class Tank& tank) const {
    // Simple collision detection: check if projectile is at the same position as tank
    // In a real game, this might be more sophisticated (e.g., bounding box or circle collision)
    float tank_x = tank.get_x();
    float tank_y = tank.get_y();
    
    // For simplicity, consider collision if positions are equal
    return (x_ == tank_x && y_ == tank_y);
}