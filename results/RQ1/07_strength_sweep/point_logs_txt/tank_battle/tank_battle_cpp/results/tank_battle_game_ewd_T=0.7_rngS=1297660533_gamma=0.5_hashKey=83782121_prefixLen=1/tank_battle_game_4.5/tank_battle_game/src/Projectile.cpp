#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance.
 */
Projectile::Projectile()
    : x_(0),
      y_(0),
      direction_(0),
      collided_(false) {}

/**
 * @brief Moves the projectile forward.
 * 
 * This method updates the projectile's position based on its current direction and speed.
 */
void Projectile::move() {
    // For simplicity, we'll just move the projectile forward by 1 unit in its current direction
    // In a real implementation, this would involve trigonometry for precise movement
    x_ += 1;  // Move right by 1 unit
}

/**
 * @brief Checks if the projectile has collided with something.
 * 
 * @return True if a collision has occurred, false otherwise.
 */
bool Projectile::check_collision() {
    // For simplicity, we'll assume collision occurs after moving a certain distance
    // In a real implementation, this would check against game boundaries or other objects
    if (!collided_) {
        // Simple collision logic: mark as collided after moving some distance
        if (x_ > 10) {  // Example: collision after moving 10 units
            collided_ = true;
        }
    }
    return collided_;
}

/**
 * @brief Gets the x-coordinate of the projectile's position.
 * 
 * @return The x-coordinate of the projectile's current position.
 */
int Projectile::get_position_x() const {
    return x_;
}

/**
 * @brief Gets the y-coordinate of the projectile's position.
 * 
 * @return The y-coordinate of the projectile's current position.
 */
int Projectile::get_position_y() const {
    return y_;
}