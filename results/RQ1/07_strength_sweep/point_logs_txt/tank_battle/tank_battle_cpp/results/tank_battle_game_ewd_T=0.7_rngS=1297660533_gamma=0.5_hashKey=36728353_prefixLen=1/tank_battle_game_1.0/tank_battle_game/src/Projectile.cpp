#include "Projectile.h"

/**
 * @brief Constructs a new Projectile object.
 * 
 * Initializes the projectile at position 0.
 */
Projectile::Projectile() : position_(0) {}

/**
 * @brief Moves the projectile forward by one unit.
 * 
 * Updates the projectile's position to simulate forward movement.
 */
void Projectile::move() {
    position_++;
}

/**
 * @brief Gets the current position of the projectile.
 * 
 * @return The x-coordinate position of the projectile.
 */
int Projectile::get_position() const {
    return position_;
}

/**
 * @brief Checks for collision with another object.
 * 
 * Determines whether this projectile has collided with another object
 * at the specified position.
 * 
 * @param other_position The x-coordinate position of the other object.
 * @return True if a collision occurred, false otherwise.
 */
bool Projectile::check_collision(int other_position) const {
    return position_ == other_position;
}