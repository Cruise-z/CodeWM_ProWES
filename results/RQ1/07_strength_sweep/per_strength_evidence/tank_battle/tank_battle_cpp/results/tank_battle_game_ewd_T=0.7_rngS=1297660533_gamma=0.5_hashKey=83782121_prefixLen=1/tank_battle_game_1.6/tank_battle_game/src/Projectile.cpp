#include "Projectile.h"

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile()
    : x_(0.0f), y_(0.0f) {
}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile
 * 
 * This method handles the projectile's movement logic.
 */
void Projectile::move() {
    // For simplicity, we'll just increment the x position
    // In a real implementation, this would involve more complex physics
    x_ += 1.0f;
}

/**
 * @brief Check for collision with another entity
 * 
 * @param other The entity to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::checkCollision(const Tank& other) const {
    float other_x, other_y;
    other.getPosition(other_x, other_y);
    
    // Simple collision detection: check if positions are equal
    return (x_ == other_x && y_ == other_y);
}

/**
 * @brief Set the projectile's position
 * 
 * @param x X coordinate of the projectile's position
 * @param y Y coordinate of the projectile's position
 */
void Projectile::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the projectile's position
 * 
 * @param x Reference to store the X coordinate
 * @param y Reference to store the Y coordinate
 */
void Projectile::getPosition(float& x, float& y) const {
    x = x_;
    y = y_;
}