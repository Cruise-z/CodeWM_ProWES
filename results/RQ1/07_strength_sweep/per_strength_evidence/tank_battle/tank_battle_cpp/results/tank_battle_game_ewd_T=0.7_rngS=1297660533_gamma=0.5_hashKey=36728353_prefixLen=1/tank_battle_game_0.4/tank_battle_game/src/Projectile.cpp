#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance.
 * 
 * Initializes the projectile at position 0.
 */
Projectile::Projectile() : position_(0) {}

/**
 * @brief Moves the projectile forward.
 * 
 * Increases the projectile's position by 1 unit.
 */
void Projectile::move() {
    position_ += 1;
}

/**
 * @brief Checks for collision with another object.
 * 
 * Determines if the projectile has collided with a target at the specified position.
 * 
 * @param target_position The position of the target to check collision against.
 * @return True if a collision occurs, false otherwise.
 */
bool Projectile::check_collision(int target_position) const {
    return position_ == target_position;
}

/**
 * @brief Gets the current position of the projectile.
 * 
 * @return The x-coordinate position of the projectile.
 */
int Projectile::get_position() const {
    return position_;
}