#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile() : x_(0), y_(0) {}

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
 * @brief Check if this projectile collides with a tank
 * 
 * @param tank The tank to check collision against
 * @return true If collision occurs
 * @return false If no collision occurs
 */
bool Projectile::checkCollision(const Tank& tank) const {
    return (x_ == tank.getX() && y_ == tank.getY());
}

/**
 * @brief Get the current x position of the projectile
 * 
 * @return int X coordinate
 */
int Projectile::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the projectile
 * 
 * @return int Y coordinate
 */
int Projectile::getY() const {
    return y_;
}

/**
 * @brief Set the position of the projectile
 * 
 * @param x X coordinate
 * @param y Y coordinate
 */
void Projectile::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}