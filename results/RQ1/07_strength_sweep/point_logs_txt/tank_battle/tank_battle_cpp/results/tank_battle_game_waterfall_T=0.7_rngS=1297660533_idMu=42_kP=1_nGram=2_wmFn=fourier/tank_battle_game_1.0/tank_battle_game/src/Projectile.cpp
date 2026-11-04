#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile()
    : x_(0), y_(0) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile to a new position
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Projectile::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the projectile's position directly
 * 
 * @param x X coordinate
 * @param y Y coordinate
 */
void Projectile::set_position(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Check if this projectile collides with another projectile
 * 
 * @param other The other projectile to check against
 * @return true If collision occurs
 * @return false If no collision occurs
 */
bool Projectile::check_collision(const Projectile& other) const {
    return (x_ == other.x_ && y_ == other.y_);
}

/**
 * @brief Get the projectile's current x position
 * 
 * @return int Current x position
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the projectile's current y position
 * 
 * @return int Current y position
 */
int Projectile::get_y() const {
    return y_;
}